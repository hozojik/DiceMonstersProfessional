package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.MonsterMaster;

@WebServlet("/GachaResultServlet")
public class GachaResultServlet extends HttpServlet {

    private static final String TEN_GACHA_MODE = "ten";

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        String gachaMode =
                (String) session.getAttribute(
                        "gachaMode");

        if (TEN_GACHA_MODE.equals(gachaMode)) {

            showTenGachaResult(
                    request,
                    response,
                    session);

            return;
        }

        showSingleGachaResult(
                request,
                response,
                session);
    }

    private void showTenGachaResult(
            HttpServletRequest request,
            HttpServletResponse response,
            HttpSession session)
            throws ServletException, IOException {

        moveSessionToRequest(
                session,
                request,
                "monsterList");

        moveSessionToRequest(
                session,
                request,
                "genderList");

        session.removeAttribute(
                "gachaMode");

        forward(
                request,
                response,
                "/gacha/gachaTenResult.jsp");
    }

    private void showSingleGachaResult(
            HttpServletRequest request,
            HttpServletResponse response,
            HttpSession session)
            throws ServletException, IOException {

        MonsterMaster monster =
                (MonsterMaster)
                session.getAttribute(
                        "monster");

        Character gender =
                (Character)
                session.getAttribute(
                        "gender");

        request.setAttribute(
                "monster",
                monster);

        request.setAttribute(
                "gender",
                gender == null
                        ? ""
                        : String.valueOf(gender));

        session.removeAttribute(
                "monster");

        session.removeAttribute(
                "gender");

        session.removeAttribute(
                "gachaMode");

        forward(
                request,
                response,
                "/gacha/gachaResult.jsp");
    }

    private void moveSessionToRequest(
            HttpSession session,
            HttpServletRequest request,
            String attributeName) {

        request.setAttribute(
                attributeName,
                session.getAttribute(
                        attributeName));

        session.removeAttribute(
                attributeName);
    }

    private void forward(
            HttpServletRequest request,
            HttpServletResponse response,
            String jspPath)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(
                        jspPath);

        dispatcher.forward(
                request,
                response);
    }
}