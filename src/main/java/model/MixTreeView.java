package model;

import java.util.List;

public class MixTreeView {
	private final Node root;
	private final List<Node> nodeList;
	private final List<Edge> edgeList;
	private final int width;
	private final int height;
	private final int currentRoute;
	private final int routeCount;

	public MixTreeView(Node root, List<Node> nodeList, List<Edge> edgeList, int width, int height, int currentRoute,
			int routeCount) {
		this.root = root;
		this.nodeList = nodeList;
		this.edgeList = edgeList;
		this.width = width;
		this.height = height;
		this.currentRoute = currentRoute;
		this.routeCount = routeCount;
	}

	public Node getRoot() {
		return root;
	}

	public List<Node> getNodeList() {
		return nodeList;
	}

	public List<Edge> getEdgeList() {
		return edgeList;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	public int getCurrentRoute() {
		return currentRoute;
	}

	public int getRouteCount() {
		return routeCount;
	}

	public static class Node {
		private final int nodeKey;
		private final int monsterId;
		private final String monsterName;
		private final int rank;
		private final boolean discovered;
		private final boolean root;
		private final boolean cycle;
		private final boolean truncated;
		private final int depth;
		private Node parent1;
		private Node parent2;
		private boolean leaf;
		private int x;
		private int y;
		private int left;
		private int top;

		public Node(int nodeKey, int monsterId, String monsterName, int rank, boolean discovered, boolean root,
				boolean cycle, boolean truncated, int depth) {
			this.nodeKey = nodeKey;
			this.monsterId = monsterId;
			this.monsterName = monsterName;
			this.rank = rank;
			this.discovered = discovered;
			this.root = root;
			this.cycle = cycle;
			this.truncated = truncated;
			this.depth = depth;
		}

		public int getNodeKey() {
			return nodeKey;
		}

		public int getMonsterId() {
			return monsterId;
		}

		public String getMonsterName() {
			return monsterName;
		}

		public int getRank() {
			return rank;
		}

		public boolean isDiscovered() {
			return discovered;
		}

		public boolean isRoot() {
			return root;
		}

		public boolean isCycle() {
			return cycle;
		}

		public boolean isTruncated() {
			return truncated;
		}

		public int getDepth() {
			return depth;
		}

		public Node getParent1() {
			return parent1;
		}

		public void setParent1(Node parent1) {
			this.parent1 = parent1;
		}

		public Node getParent2() {
			return parent2;
		}

		public void setParent2(Node parent2) {
			this.parent2 = parent2;
		}

		public boolean isLeaf() {
			return leaf;
		}

		public void setLeaf(boolean leaf) {
			this.leaf = leaf;
		}

		public int getX() {
			return x;
		}

		public void setX(int x) {
			this.x = x;
		}

		public int getY() {
			return y;
		}

		public void setY(int y) {
			this.y = y;
		}

		public int getLeft() {
			return left;
		}

		public void setLeft(int left) {
			this.left = left;
		}

		public int getTop() {
			return top;
		}

		public void setTop(int top) {
			this.top = top;
		}
	}

	public static class Edge {
		private final String path;

		public Edge(String path) {
			this.path = path;
		}

		public String getPath() {
			return path;
		}
	}
}