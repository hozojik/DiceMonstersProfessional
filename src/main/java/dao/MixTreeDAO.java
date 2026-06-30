package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import model.MixTreeView;
import model.MixTreeView.Edge;
import model.MixTreeView.Node;
import util.DBManagerSSS;

public class MixTreeDAO {

	private static final int MAX_DEPTH = 10;

	private static final int NODE_WIDTH = 150;
	private static final int NODE_HEIGHT = 170;

	private static final int HORIZONTAL_GAP = 185;
	private static final int VERTICAL_GAP = 210;

	private static final int HORIZONTAL_MARGIN = 70;
	private static final int VERTICAL_MARGIN = 50;

	private int nodeSequence;

	public MixTreeView buildTree(
			int targetMonsterId,
			Set<Integer> discoveredIds,
			int requestedRoute) {

		try {
			LoadedData loadedData = loadAllData();

			if (!loadedData.monsterMap.containsKey(targetMonsterId)) {
				return null;
			}

			Set<Integer> discoveredSet = discoveredIds == null
					? Collections.emptySet()
					: discoveredIds;

			List<RecipeInfo> targetRecipeList = loadedData.recipeMap.getOrDefault(
					targetMonsterId,
					Collections.emptyList());

			int routeCount = Math.max(1, targetRecipeList.size());

			int currentRoute = Math.max(
					1,
					Math.min(requestedRoute, routeCount));

			nodeSequence = 1;

			Node root = buildNode(
					targetMonsterId,
					0,
					true,
					currentRoute - 1,
					new HashSet<>(),
					discoveredSet,
					loadedData);

			if (root == null) {
				return null;
			}

			LeafPosition leafPosition = new LeafPosition();

			assignHorizontalPosition(
					root,
					leafPosition);

			int leafCount = Math.max(
					1,
					leafPosition.leafCount);

			int naturalWidth = HORIZONTAL_MARGIN * 2
					+ NODE_WIDTH
					+ Math.max(
							0,
							leafCount - 1)
							* HORIZONTAL_GAP;

			int canvasWidth = Math.max(
					960,
					naturalWidth);

			int horizontalOffset = (canvasWidth - naturalWidth) / 2;

			int maxDepth = findMaxDepth(
					root);

			int canvasHeight = VERTICAL_MARGIN * 2
					+ NODE_HEIGHT
					+ maxDepth * VERTICAL_GAP;

			List<Node> nodeList = new ArrayList<>();

			applyPosition(
					root,
					maxDepth,
					horizontalOffset,
					nodeList);

			List<Edge> edgeList = new ArrayList<>();

			createEdges(
					root,
					edgeList);

			return new MixTreeView(
					root,
					nodeList,
					edgeList,
					canvasWidth,
					canvasHeight,
					currentRoute,
					routeCount);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	private LoadedData loadAllData()
			throws Exception {

		Map<Integer, MonsterInfo> monsterMap = new HashMap<>();

		Map<Integer, List<RecipeInfo>> recipeMap = new HashMap<>();

		String monsterSql = """
				SELECT
					monsterID,
					monster_name,
					rank
				FROM monster_master
				ORDER BY monsterID
				""";

		String recipeSql = """
				SELECT
					mixmonster_1,
					mixmonster_2,
					result_monster
				FROM mix_monster
				ORDER BY mix_number
				""";

		try (Connection conn = DBManagerSSS.getConnection()) {

			try (PreparedStatement pstmt = conn.prepareStatement(
					monsterSql);

					ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					MonsterInfo monster = new MonsterInfo(
							rs.getInt(
									"monsterID"),
							rs.getString(
									"monster_name"),
							rs.getInt(
									"rank"));

					monsterMap.put(
							monster.monsterId,
							monster);
				}
			}

			try (PreparedStatement pstmt = conn.prepareStatement(
					recipeSql);

					ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					RecipeInfo recipe = new RecipeInfo(
							rs.getInt(
									"mixmonster_1"),
							rs.getInt(
									"mixmonster_2"),
							rs.getInt(
									"result_monster"));

					recipeMap.computeIfAbsent(
							recipe.resultMonsterId,
							key -> new ArrayList<>())
							.add(recipe);
				}
			}
		}

		return new LoadedData(
				monsterMap,
				recipeMap);
	}

	private Node buildNode(
			int monsterId,
			int depth,
			boolean root,
			int rootRouteIndex,
			Set<Integer> currentPath,
			Set<Integer> discoveredIds,
			LoadedData loadedData) {

		MonsterInfo monster = loadedData.monsterMap.get(
				monsterId);

		if (monster == null) {
			return null;
		}

		boolean cycle = currentPath.contains(
				monsterId);

		boolean truncated = depth >= MAX_DEPTH;

		Node node = new Node(
				nodeSequence++,
				monster.monsterId,
				monster.monsterName,
				monster.rank,
				discoveredIds.contains(
						monster.monsterId),
				root,
				cycle,
				truncated,
				depth);

		if (cycle || truncated) {
			node.setLeaf(true);
			return node;
		}

		List<RecipeInfo> recipeList = loadedData.recipeMap.getOrDefault(
				monsterId,
				Collections.emptyList());

		if (recipeList.isEmpty()) {
			node.setLeaf(true);
			return node;
		}

		int recipeIndex = root
				? Math.min(
						rootRouteIndex,
						recipeList.size() - 1)
				: 0;

		RecipeInfo recipe = recipeList.get(
				recipeIndex);

		Set<Integer> nextPath = new HashSet<>(
				currentPath);

		nextPath.add(
				monsterId);

		Node parent1 = buildNode(
				recipe.parent1Id,
				depth + 1,
				false,
				0,
				nextPath,
				discoveredIds,
				loadedData);

		Node parent2 = buildNode(
				recipe.parent2Id,
				depth + 1,
				false,
				0,
				nextPath,
				discoveredIds,
				loadedData);

		node.setParent1(
				parent1);

		node.setParent2(
				parent2);

		node.setLeaf(
				parent1 == null
						&& parent2 == null);

		return node;
	}

	private int assignHorizontalPosition(
			Node node,
			LeafPosition leafPosition) {

		List<Node> childList = getChildren(
				node);

		if (childList.isEmpty()) {

			int centerX = HORIZONTAL_MARGIN
					+ NODE_WIDTH / 2
					+ leafPosition.leafCount
							* HORIZONTAL_GAP;

			node.setX(
					centerX);

			leafPosition.leafCount++;

			return centerX;
		}

		int totalX = 0;

		for (Node child : childList) {
			totalX += assignHorizontalPosition(
					child,
					leafPosition);
		}

		int centerX = totalX / childList.size();

		node.setX(
				centerX);

		return centerX;
	}

	private int findMaxDepth(
			Node node) {

		int maxDepth = node.getDepth();

		if (node.getParent1() != null) {
			maxDepth = Math.max(
					maxDepth,
					findMaxDepth(
							node.getParent1()));
		}

		if (node.getParent2() != null) {
			maxDepth = Math.max(
					maxDepth,
					findMaxDepth(
							node.getParent2()));
		}

		return maxDepth;
	}

	private void applyPosition(
			Node node,
			int maxDepth,
			int horizontalOffset,
			List<Node> nodeList) {

		int centerX = node.getX()
				+ horizontalOffset;

		int centerY = VERTICAL_MARGIN
				+ NODE_HEIGHT / 2
				+ (maxDepth
						- node.getDepth())
						* VERTICAL_GAP;

		node.setX(
				centerX);

		node.setY(
				centerY);

		node.setLeft(
				centerX
						- NODE_WIDTH / 2);

		node.setTop(
				centerY
						- NODE_HEIGHT / 2);

		nodeList.add(
				node);

		if (node.getParent1() != null) {
			applyPosition(
					node.getParent1(),
					maxDepth,
					horizontalOffset,
					nodeList);
		}

		if (node.getParent2() != null) {
			applyPosition(
					node.getParent2(),
					maxDepth,
					horizontalOffset,
					nodeList);
		}
	}

	private void createEdges(
			Node resultNode,
			List<Edge> edgeList) {

		if (resultNode.getParent1() != null) {

			edgeList.add(
					createEdge(
							resultNode.getParent1(),
							resultNode));

			createEdges(
					resultNode.getParent1(),
					edgeList);
		}

		if (resultNode.getParent2() != null) {

			edgeList.add(
					createEdge(
							resultNode.getParent2(),
							resultNode));

			createEdges(
					resultNode.getParent2(),
					edgeList);
		}
	}

	private Edge createEdge(
			Node materialNode,
			Node resultNode) {

		int startX = materialNode.getX();

		int startY = materialNode.getY()
				+ NODE_HEIGHT / 2;

		int endX = resultNode.getX();

		int endY = resultNode.getY()
				- NODE_HEIGHT / 2;

		int middleY = startY
				+ (endY - startY) / 2;

		String path = "M " + startX
				+ " " + startY
				+ " V " + middleY
				+ " H " + endX
				+ " V " + endY;

		return new Edge(
				path);
	}

	private List<Node> getChildren(
			Node node) {

		List<Node> childList = new ArrayList<>();

		if (node.getParent1() != null) {
			childList.add(
					node.getParent1());
		}

		if (node.getParent2() != null) {
			childList.add(
					node.getParent2());
		}

		return childList;
	}

	private static class LeafPosition {

		private int leafCount;
	}

	private static class LoadedData {

		private final Map<Integer, MonsterInfo> monsterMap;
		private final Map<Integer, List<RecipeInfo>> recipeMap;

		private LoadedData(
				Map<Integer, MonsterInfo> monsterMap,
				Map<Integer, List<RecipeInfo>> recipeMap) {

			this.monsterMap = monsterMap;
			this.recipeMap = recipeMap;
		}
	}

	private static class MonsterInfo {

		private final int monsterId;
		private final String monsterName;
		private final int rank;

		private MonsterInfo(
				int monsterId,
				String monsterName,
				int rank) {

			this.monsterId = monsterId;
			this.monsterName = monsterName;
			this.rank = rank;
		}
	}

	private static class RecipeInfo {

		private final int parent1Id;
		private final int parent2Id;
		private final int resultMonsterId;

		private RecipeInfo(
				int parent1Id,
				int parent2Id,
				int resultMonsterId) {

			this.parent1Id = parent1Id;
			this.parent2Id = parent2Id;
			this.resultMonsterId = resultMonsterId;
		}
	}
}
