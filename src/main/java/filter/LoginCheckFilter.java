package filter;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/*")
public class LoginCheckFilter extends HttpFilter {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doFilter(
			HttpServletRequest request,
			HttpServletResponse response,
			FilterChain chain)
			throws IOException, ServletException {

		String contextPath = request.getContextPath();

		String uri = request.getRequestURI();

		String target = uri.substring(
				contextPath.length());

		// ログイン不要ページ
		if (target.equals("/LoginServlet")
				|| target.equals("/RegisterServlet")
				|| target.equals("/LogoutServlet")
				|| target.equals("/login.jsp")
				|| target.equals("/register.jsp")
				|| target.startsWith("/css/")
				|| target.startsWith("/js/")
				|| target.startsWith("/images/")
				|| target.startsWith("/video/")
				|| target.startsWith("/favicon")) {

			chain.doFilter(
					request,
					response);

			return;
		}

		HttpSession session = request.getSession(
				false);

		if (session == null
				|| session.getAttribute(
						"loginPlayer") == null) {

			response.sendRedirect(
					contextPath
							+ "/LoginServlet");

			return;
		}

		chain.doFilter(
				request,
				response);
	}
}