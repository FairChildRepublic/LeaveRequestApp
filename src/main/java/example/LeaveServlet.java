package example;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controller Servlet for handling leave form submission.
 * Processes POST, validates dates, creates model, and renders response HTML.
 */
@WebServlet("/LeaveServlet")
public class LeaveServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Extract parameters from request
        String name = request.getParameter("name");
        String startDate = request.getParameter("startDate");
        String endDate = request.getParameter("endDate");
        String reason = request.getParameter("reason");

        // Create model object
        LeaveRequest leave = new LeaveRequest(name, startDate, endDate, reason);

        // Set response type to HTML
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Validate dates
//        if (leave.isValid()) {
//            // Success: Display confirmation
//            out.println("<h1>Leave Request Submitted</h1>");
//            out.println("<p>Name: " + leave.getName() + "</p>");
//            out.println("<p>Start Date: " + leave.getStartDate() + "</p>");
//            out.println("<p>End Date: " + leave.getEndDate() + "</p>");
//            out.println("<p>Reason: " + leave.getReason() + "</p>");
//        } else {
//            // Error: Display message and link back to form
//            out.println("<h1>Error: Invalid Dates</h1>");
//            out.println("<p>Start date must be before or equal to end date.</p>");
//            out.println("<a href='leave_form.html'>Go back to form</a>");
//        }
        
     // Validate dates
        if (leave.isValid()) {
            // Success: Display beautiful confirmation page
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Leave Request Confirmed</title>");
            out.println("<style>");
            out.println("* { margin: 0; padding: 0; box-sizing: border-box; }");
            out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; display: flex; align-items: center; justify-content: center; padding: 20px; }");
            out.println(".success-container { background: white; border-radius: 12px; box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1); padding: 40px; width: 100%; max-width: 600px; text-align: center; position: relative; overflow: hidden; animation: slideIn 0.6s ease-out; }");
            out.println(".success-container::before { content: ''; position: absolute; top: 0; left: 0; right: 0; height: 4px; background: linear-gradient(90deg, #27ae60, #2ecc71); }");
            out.println(".success-icon { width: 80px; height: 80px; background: linear-gradient(135deg, #27ae60, #2ecc71); border-radius: 50%; display: flex; align-items: center; justify-content: center; margin: 0 auto 20px; animation: bounceIn 0.8s ease-out 0.3s both; }");
            out.println(".checkmark { color: white; font-size: 40px; font-weight: bold; }");
            out.println(".success-title { color: #27ae60; font-size: 32px; font-weight: 600; margin-bottom: 10px; }");
            out.println(".success-subtitle { color: #7f8c8d; font-size: 16px; margin-bottom: 30px; }");
            out.println(".details-card { background: #f8f9fa; border-radius: 8px; padding: 24px; margin: 20px 0; border-left: 4px solid #27ae60; }");
            out.println(".detail-item { display: flex; justify-content: space-between; align-items: center; padding: 12px 0; border-bottom: 1px solid #e1e8ed; }");
            out.println(".detail-item:last-child { border-bottom: none; }");
            out.println(".detail-label { font-weight: 600; color: #34495e; }");
            out.println(".detail-value { color: #2c3e50; font-weight: 500; }");
            out.println(".action-buttons { margin-top: 30px; }");
            out.println(".btn { display: inline-block; padding: 12px 24px; margin: 0 8px; border-radius: 6px; text-decoration: none; font-weight: 600; transition: all 0.3s ease; }");
            out.println(".btn-primary { background: linear-gradient(135deg, #667eea, #764ba2); color: white; }");
            out.println(".btn-secondary { background: #ecf0f1; color: #34495e; }");
            out.println(".btn:hover { transform: translateY(-2px); box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15); }");
            out.println("@keyframes slideIn { from { opacity: 0; transform: translateY(30px); } to { opacity: 1; transform: translateY(0); } }");
            out.println("@keyframes bounceIn { 0% { opacity: 0; transform: scale(0.3); } 50% { opacity: 1; transform: scale(1.1); } 100% { opacity: 1; transform: scale(1); } }");
            out.println("@media (max-width: 480px) { .success-container { padding: 30px 20px; } .detail-item { flex-direction: column; align-items: flex-start; gap: 4px; } }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='success-container'>");
            out.println("<div class='success-icon'><span class='checkmark'>✓</span></div>");
            out.println("<h1 class='success-title'>Request Submitted Successfully!</h1>");
            out.println("<p class='success-subtitle'>Your leave request has been received and is pending approval</p>");
            
            out.println("<div class='details-card'>");
            out.println("<div class='detail-item'><span class='detail-label'>Employee Name:</span><span class='detail-value'>" + leave.getName() + "</span></div>");
            out.println("<div class='detail-item'><span class='detail-label'>Start Date:</span><span class='detail-value'>" + leave.getStartDate() + "</span></div>");
            out.println("<div class='detail-item'><span class='detail-label'>End Date:</span><span class='detail-value'>" + leave.getEndDate() + "</span></div>");
            out.println("<div class='detail-item'><span class='detail-label'>Reason:</span><span class='detail-value'>" + leave.getReason() + "</span></div>");
            out.println("</div>");
            
            out.println("<div class='action-buttons'>");
            out.println("<a href='leave_form.html' class='btn btn-primary'>Submit Another Request</a>");
           // out.println("<a href='dashboard.html' class='btn btn-secondary'>Return to Dashboard</a>");
            out.println("</div>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
            
        } else {
            // Error: Display beautiful error page
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Leave Request Error</title>");
            out.println("<style>");
            out.println("* { margin: 0; padding: 0; box-sizing: border-box; }");
            out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: linear-gradient(135deg, #e74c3c 0%, #c0392b 100%); min-height: 100vh; display: flex; align-items: center; justify-content: center; padding: 20px; }");
            out.println(".error-container { background: white; border-radius: 12px; box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1); padding: 40px; width: 100%; max-width: 500px; text-align: center; position: relative; overflow: hidden; animation: slideIn 0.6s ease-out; }");
            out.println(".error-container::before { content: ''; position: absolute; top: 0; left: 0; right: 0; height: 4px; background: linear-gradient(90deg, #e74c3c, #c0392b); }");
            out.println(".error-icon { width: 80px; height: 80px; background: linear-gradient(135deg, #e74c3c, #c0392b); border-radius: 50%; display: flex; align-items: center; justify-content: center; margin: 0 auto 20px; animation: shake 0.8s ease-out; }");
            out.println(".error-mark { color: white; font-size: 40px; font-weight: bold; }");
            out.println(".error-title { color: #e74c3c; font-size: 28px; font-weight: 600; margin-bottom: 10px; }");
            out.println(".error-message { color: #7f8c8d; font-size: 16px; margin-bottom: 30px; line-height: 1.5; }");
            out.println(".error-details { background: #fdf2f2; border-radius: 8px; padding: 20px; margin: 20px 0; border-left: 4px solid #e74c3c; }");
            out.println(".error-text { color: #c0392b; font-weight: 500; }");
            out.println(".action-buttons { margin-top: 30px; }");
            out.println(".btn { display: inline-block; padding: 12px 24px; margin: 0 8px; border-radius: 6px; text-decoration: none; font-weight: 600; transition: all 0.3s ease; }");
            out.println(".btn-primary { background: linear-gradient(135deg, #667eea, #764ba2); color: white; }");
            out.println(".btn-secondary { background: #ecf0f1; color: #34495e; }");
            out.println(".btn:hover { transform: translateY(-2px); box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15); }");
            out.println("@keyframes slideIn { from { opacity: 0; transform: translateY(30px); } to { opacity: 1; transform: translateY(0); } }");
            out.println("@keyframes shake { 0%, 100% { transform: translateX(0); } 10%, 30%, 50%, 70%, 90% { transform: translateX(-5px); } 20%, 40%, 60%, 80% { transform: translateX(5px); } }");
            out.println("@media (max-width: 480px) { .error-container { padding: 30px 20px; } }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='error-container'>");
            out.println("<div class='error-icon'><span class='error-mark'>✕</span></div>");
            out.println("<h1 class='error-title'>Invalid Date Range</h1>");
            out.println("<p class='error-message'>We found an issue with your leave request dates</p>");
            
            out.println("<div class='error-details'>");
            out.println("<p class='error-text'>Start date must be before or equal to the end date. Please check your dates and try again.</p>");
            out.println("</div>");
            
            out.println("<div class='action-buttons'>");
            out.println("<a href='leave_form.html' class='btn btn-primary'>Fix My Request</a>");
            out.println("<a href='help.html' class='btn btn-secondary'>Need Help?</a>");
            out.println("</div>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }

        out.close();
    }
}