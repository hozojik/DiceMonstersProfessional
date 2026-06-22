package util;

import jakarta.servlet.http.HttpServletRequest;

public class PaginationUtil {

	public static int getPage(
			HttpServletRequest request) {

		try {

			String pageParam = request.getParameter(
					"page");

			if (pageParam != null) {

				return Integer.parseInt(
						pageParam);
			}

		} catch (Exception e) {
		}

		return 1;
	}

}
