package model;

public class PageInfo {

	private int page;

	private int limit;

	private int totalCount;

	public PageInfo(
			int page,
			int limit,
			int totalCount) {

		this.page = page;
		this.limit = limit;
		this.totalCount = totalCount;
	}

	public int getPage() {

		return page;
	}

	public int getLimit() {

		return limit;
	}

	public int getTotalCount() {

		return totalCount;
	}

	public boolean isHasNextPage() {

		return page * limit < totalCount;
	}

	public boolean isHasPrevPage() {

		return page > 1;
	}

	public int getMaxPage() {

		if (limit <= 0) {

			return 1;
		}

		if (totalCount == 0) {

			return 1;
		}

		return (int) Math.ceil(
				(double) totalCount / limit);
	}

}
