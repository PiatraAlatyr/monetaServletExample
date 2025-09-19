package moneyExample;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.money.Monetary;
import javax.money.MonetaryAmount;
import javax.money.convert.CurrencyConversion;
import javax.money.convert.MonetaryConversions;
import javax.money.format.MonetaryFormats;

import java.io.IOException;
import java.util.Locale;

@WebServlet("/convert")
public class CurrencyConvertServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String amountStr = req.getParameter("amount");
        String fromCur = req.getParameter("from");
        String toCur = req.getParameter("to");

        if (amountStr == null || fromCur == null || toCur == null) {
            req.setAttribute("error", "Введите сумму, исходную валюту и целевую валюту");
            req.getRequestDispatcher("index.jsp").forward(req, resp);
            return;
        }

        try {
            MonetaryAmount amount = Monetary.getDefaultAmountFactory()
                    .setCurrency(fromCur)
                    .setNumber(Double.parseDouble(amountStr))
                    .create();

            CurrencyConversion conversion = MonetaryConversions.getConversion(toCur);
            MonetaryAmount converted = amount.with(conversion);

            String formatted = MonetaryFormats.getAmountFormat(
                    javax.money.format.AmountFormatQueryBuilder.of(Locale.US)
                            .set("pattern", "#,##0.00 ¤")
                            .build()
            ).format(converted);

            req.setAttribute("result",
                    "Исходная сумма: " + amount + " → " + formatted);

        } catch (Exception e) {
            req.setAttribute("error", "Ошибка: " + e.getMessage());
        }

        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }
}
