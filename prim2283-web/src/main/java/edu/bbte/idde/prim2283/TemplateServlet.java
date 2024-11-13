package edu.bbte.idde.prim2283;

import edu.bbte.idde.prim2283.config.ThymeleafEngineFactory;
import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.dataacces.factory.DAOFactory;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.TourService;
import edu.bbte.idde.prim2283.service.TourServiceImpl;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.thymeleaf.context.Context;

import java.io.IOException;
import java.util.List;

@WebServlet("/tourList")
public class TemplateServlet extends HttpServlet {
    private static final Logger LOG = LoggerFactory.getLogger(TemplateServlet.class);
    private TourService tourService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        LOG.info("Initializing servlet!");
        TourDAO tourDAO = DAOFactory.getDAOFactory().getTourDAO();
        tourService = new TourServiceImpl(tourDAO);
    }

    @Override
    public void destroy() {
        super.destroy();
        LOG.info("Destroying servlet!");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("GET arrived to templateServlet!");
        List<Tour> tours;
        tours = tourService.getAllTours();

        Context context = new Context();
        context.setVariable("tours", tours); //átadom az adatokat a sablonnak
        ThymeleafEngineFactory.getEngine().process("tours.html", context, resp.getWriter());
    }
}
