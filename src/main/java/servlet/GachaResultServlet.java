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
public class GachaResultServlet
        extends HttpServlet {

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

        // =========================
        // 10連ガチャ
        // =========================
        if ("ten".equals(gachaMode)) {

            request.setAttribute(
                    "monsterList",
                    session.getAttribute(
                            "monsterList"));

            request.setAttribute(
                    "genderList",
                    session.getAttribute(
                            "genderList"));

            session.removeAttribute(
                    "monsterList");

            session.removeAttribute(
                    "genderList");

            session.removeAttribute(
                    "gachaMode");

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher(
                            "/gacha/gachaTenResult.jsp");

            dispatcher.forward(
                    request,
                    response);

            return;
        }

        // =========================
        // 単発ガチャ
        // =========================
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
                gender);

        session.removeAttribute(
                "monster");

        session.removeAttribute(
                "gender");

        session.removeAttribute(
                "gachaMode");

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(
                        "/gacha/gachaResult.jsp");

        dispatcher.forward(
                request,
                response);
    }
}