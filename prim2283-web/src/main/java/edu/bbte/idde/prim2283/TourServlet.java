package edu.bbte.idde.prim2283;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.prim2283.dataacces.exceptions.TourNotFoundException;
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

import java.io.IOException;

@WebServlet("/tours")
public class TourServlet extends HttpServlet {
    private static final Logger LOG = LoggerFactory.getLogger(TourServlet.class);
    private TourService tourService;
    private ObjectMapper objectMapper;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        LOG.info("Initializing servlet!");
        tourService = new TourServiceImpl();
        objectMapper = new ObjectMapper();
    }

    @Override
    public void destroy() {
        super.destroy();
        LOG.info("Destroying servlet!");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("GET arrived to servlet!");
        String tourId = req.getParameter("id");
        resp.setContentType("application/json");

        try {
            if (tourId != null) {
                LOG.info("Tour ID: " + tourId);
                Tour tour = tourService.getTourById(Integer.parseInt(tourId));
                objectMapper.writeValue(resp.getOutputStream(), tour);
            } else {
                objectMapper.writeValue(resp.getOutputStream(), tourService.getAllTours());
            }
        } catch (NumberFormatException e) {
            LOG.error("GET-Invalid ID format!");
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().println(e.getMessage());
        } catch (TourNotFoundException e) {
            LOG.error("Error while getting tour by id: {}", tourId, e);
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("POST arrived to servlet!");
        resp.setContentType("application/json");

        try {
            Tour newTour = objectMapper.readValue(req.getInputStream(), Tour.class);
            if (!validTourFields(newTour, resp)) {
                return;
            }

            tourService.createTour(newTour);
            LOG.info("Tour created successfully!");
            resp.setStatus(HttpServletResponse.SC_CREATED);
            objectMapper.writeValue(resp.getOutputStream(), newTour);
        } catch (IOException e) {
            LOG.error("Error while creating tour: {}", e);
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("Invalid request body: " + e.getMessage());
        } catch (NumberFormatException e) {
            LOG.error("Invalid number for price!", e);
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("Price must be a positive value!" + e.getMessage());
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("DELETE arrived to servlet!");
        resp.setContentType("application/json");
        String tourId = req.getParameter("id");

        if (tourId != null) {
            LOG.info("Deleting tour with ID: {}", tourId);
            try {
                int id = Integer.parseInt(tourId);
                tourService.deleteTour(id);
                LOG.info("Tour deleted successfully!");
                resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
            } catch (NumberFormatException e) {
                LOG.error("DELETE-Invalid ID format!");
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().println(e.getMessage());
            } catch (TourNotFoundException e) {
                LOG.error("Tour with ID {} not found!", tourId, e);
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                resp.getWriter().write("Tour with ID " + tourId + " not found!");
            }
        } else {
            LOG.error("DELETE-ID missing!");
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("PUT arrived to servlet!");
        resp.setContentType("application/json");
        String tourId = req.getParameter("id");
        if (tourId != null) {
            LOG.info("Updating tour with ID: {}", tourId);
            try {
                Tour updatedTour = objectMapper.readValue(req.getInputStream(), Tour.class);

                if (!validTourFields(updatedTour, resp)) {
                    return;
                }

                int id = Integer.parseInt(tourId);
                updatedTour.setId(id);
                tourService.updateTour(updatedTour);
                LOG.info("Tour updated successfully!");
                resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
                objectMapper.writeValue(resp.getOutputStream(), updatedTour);
            } catch (NumberFormatException e) {
                LOG.error("PUT-Invalid ID format!");
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().println(e.getMessage());
            } catch (TourNotFoundException e) {
                LOG.error("Tour with ID {} not found!", tourId, e);
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                resp.getWriter().write("Tour with ID " + tourId + " not found!");
            } catch (JsonParseException | JsonMappingException e) {
                LOG.error("PUT-Invalid JSON format!");
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().println(e.getMessage());
            }
        } else {
            LOG.error("PUT-ID missing!");
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    private boolean validTourFields(Tour tour, HttpServletResponse resp) throws IOException {
        if (tour.getName().isBlank() || tour.getStartPlace().isBlank()
                || tour.getEndPlace().isBlank() || tour.getStartTime().isBlank()) {
            LOG.error("Missing required fields in the tour object!");
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("Missing required fields in the tour object!");
            return false;
        }

        if (tour.getPrice() <= 0.0) {
            LOG.error("Invalid price!");
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("Invalid price!");
            return false;
        }
        return true;
    }
}
