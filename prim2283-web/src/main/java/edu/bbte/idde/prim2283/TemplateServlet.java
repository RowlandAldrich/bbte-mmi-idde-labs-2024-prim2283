package edu.bbte.idde.prim2283;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.prim2283.config.ThymeleafConfig;
import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.dataacces.factory.DAOFactory;
import edu.bbte.idde.prim2283.service.TourServiceImpl;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.thymeleaf.TemplateEngine;

@WebServlet("/tourlist")
public class TemplateServlet extends HttpServlet {
    private static final Logger LOG = LoggerFactory.getLogger(TemplateServlet.class);
    private TemplateEngine templateEngine;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        LOG.info("Initializing servlet!");
        templateEngine = ThymeleafConfig.templateEngine();
    }


}
