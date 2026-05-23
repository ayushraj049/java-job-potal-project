package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import com.jobportal.utility.DBConnection;

public final class viewApplicants_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");

String jobIdStr = request.getParameter("job_id");

if(jobIdStr == null){
    response.sendRedirect("myJobs.jsp");
    return;
}

int jobId = Integer.parseInt(jobIdStr);

      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <title>Applicants</title>\n");
      out.write("\n");
      out.write("    <!-- Bootstrap -->\n");
      out.write("    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css\" rel=\"stylesheet\">\n");
      out.write("\n");
      out.write("    <!-- Icons -->\n");
      out.write("    <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css\">\n");
      out.write("\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            background: #f2f2f2;\n");
      out.write("        }\n");
      out.write("        .card {\n");
      out.write("            border-radius: 10px;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<!-- NAVBAR -->\n");
      out.write("<nav class=\"navbar navbar-dark bg-primary px-3\">\n");
      out.write("    <a class=\"navbar-brand text-white\" href=\"home.jsp\">JobPortal</a>\n");
      out.write("    <div>\n");
      out.write("        <a href=\"myJobs.jsp\" class=\"btn btn-light btn-sm\">Back</a>\n");
      out.write("        <a href=\"LogoutServlet\" class=\"btn btn-danger btn-sm\">Logout</a>\n");
      out.write("    </div>\n");
      out.write("</nav>\n");
      out.write("\n");
      out.write("<div class=\"container mt-4\">\n");
      out.write("\n");
      out.write("<h3>??? Applicants List</h3>\n");
      out.write("<hr>\n");
      out.write("\n");

Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
    "SELECT users.id, users.name, users.email, applications.status " +
    "FROM applications " +
    "JOIN users ON applications.user_id = users.id " +
    "WHERE applications.job_id=?"
);

ps.setInt(1, jobId);

ResultSet rs = ps.executeQuery();

while(rs.next()){

      out.write("\n");
      out.write("\n");
      out.write("<div class=\"card shadow p-3 mb-3\">\n");
      out.write("\n");
      out.write("    <h5>");
      out.print( rs.getString("name") );
      out.write("</h5>\n");
      out.write("    <p><b>Email:</b> ");
      out.print( rs.getString("email") );
      out.write("</p>\n");
      out.write("    <p><b>Current Status:</b> ");
      out.print( rs.getString("status") );
      out.write("</p>\n");
      out.write("\n");
      out.write("    <!-- STATUS UPDATE FORM -->\n");
      out.write("    <form action=\"UpdateStatusServlet\" method=\"post\">\n");
      out.write("\n");
      out.write("        <input type=\"hidden\" name=\"user_id\" value=\"");
      out.print( rs.getInt("id") );
      out.write("\">\n");
      out.write("        <input type=\"hidden\" name=\"job_id\" value=\"");
      out.print( jobId );
      out.write("\">\n");
      out.write("\n");
      out.write("        <select name=\"status\" class=\"form-control mb-2\">\n");
      out.write("            <option value=\"Pending\">Pending</option>\n");
      out.write("            <option value=\"Selected\">Selected</option>\n");
      out.write("            <option value=\"Rejected\">Rejected</option>\n");
      out.write("        </select>\n");
      out.write("\n");
      out.write("        <button class=\"btn btn-success btn-sm\">\n");
      out.write("            <i class=\"fa fa-check\"></i> Update\n");
      out.write("        </button>\n");
      out.write("\n");
      out.write("    </form>\n");
      out.write("\n");
      out.write("</div>\n");
      out.write("\n");

}

      out.write("\n");
      out.write("\n");
      out.write("</div>\n");
      out.write("\n");
      out.write("</body>\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
