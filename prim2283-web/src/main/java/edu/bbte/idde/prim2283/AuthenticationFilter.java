package edu.bbte.idde.prim2283;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@WebFilter("/tourList")
public class AuthenticationFilter extends HttpFilter {

    private static final Logger LOG = LoggerFactory.getLogger(AuthenticationFilter.class);

    @Override
    public void init() {
        LOG.info("Initializing user filter");
    }

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        LOG.info("Filtering user");
        if (req.getSession().getAttribute("username") == null) {
            res.sendRedirect("login.html");
        } else {
            chain.doFilter(req, res);
        }
    }
}
