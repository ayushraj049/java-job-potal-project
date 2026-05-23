package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import com.jobportal.utility.DBConnection;

public final class jobs_jsp extends org.apache.jasper.runtime.HttpJspBase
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

String user = (String) session.getAttribute("user");
Integer userId = (Integer) session.getAttribute("userId");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <title>Jobs</title>\n");
      out.write("\n");
      out.write("    <!-- Bootstrap -->\n");
      out.write("    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css\" rel=\"stylesheet\">\n");
      out.write("\n");
      out.write("    <!-- Font -->\n");
      out.write("    <link href=\"https://fonts.googleapis.com/css2?family=Poppins&display=swap\" rel=\"stylesheet\">\n");
      out.write("\n");
      out.write("    <!-- Icons -->\n");
      out.write("    <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css\">\n");
      out.write("\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            background: #f2f2f2;\n");
      out.write("            font-family: 'Poppins', sans-serif;\n");
      out.write("        }\n");
      out.write("        .job-card {\n");
      out.write("            transition: 0.3s;\n");
      out.write("            border-radius: 12px;\n");
      out.write("        }\n");
      out.write("        .job-card:hover {\n");
      out.write("            transform: scale(1.02);\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<!-- NAVBAR -->\n");
      out.write("<nav class=\"navbar navbar-dark bg-primary px-3 shadow\">\n");
      out.write("    <a class=\"navbar-brand text-white\" href=\"home.jsp\">JobPortal</a>\n");
      out.write("\n");
      out.write("    <div>\n");
      out.write("        <a href=\"home.jsp\" class=\"btn btn-light btn-sm\">Home</a>\n");
      out.write("        <a href=\"appliedJobs.jsp\" class=\"btn btn-light btn-sm\">Applied</a>\n");
      out.write("        <a href=\"myJobs.jsp\" class=\"btn btn-light btn-sm\">My Jobs</a>\n");
      out.write("        <a href=\"LogoutServlet\" class=\"btn btn-danger btn-sm\">Logout</a>\n");
      out.write("    </div>\n");
      out.write("</nav>\n");
      out.write("\n");
      out.write("<div class=\"container mt-4\">\n");
      out.write("\n");
      out.write("<h3 class=\"mb-3\">? Available Jobs</h3>\n");
      out.write("\n");
      out.write("<!-- SEARCH -->\n");
      out.write("<form method=\"get\" class=\"mb-3\">\n");
      out.write("    <input class=\"form-control\" type=\"text\" name=\"search\" placeholder=\"Search jobs...\">\n");
      out.write("</form>\n");
      out.write("\n");

String msg = request.getParameter("msg");
if("already".equals(msg)){

      out.write("\n");
      out.write("<p class=\"text-danger\">You already applied</p>\n");

} else if("applied".equals(msg)){

      out.write("\n");
      out.write("<p class=\"text-success\">Applied successfully</p>\n");

}

      out.write('\n');
      out.write('\n');

String search = request.getParameter("search");

Connection con = DBConnection.getConnection();

String query = "SELECT * FROM jobs";

if(search != null && !search.isEmpty()){
    query = "SELECT * FROM jobs WHERE title LIKE '%" + search + "%'";
}

PreparedStatement ps = con.prepareStatement(query);
ResultSet rs = ps.executeQuery();

while(rs.next()){

      out.write("\n");
      out.write("\n");
      out.write("<div class=\"card job-card shadow p-3 mb-3\">\n");
      out.write("\n");
      out.write("    <h5>");
      out.print( rs.getString("title") );
      out.write("</h5>\n");
      out.write("\n");
      out.write("    <p class=\"text-muted mb-1\">\n");
      out.write("        <b>");
      out.print( rs.getString("company") );
      out.write("</b>\n");
      out.write("    </p>\n");
      out.write("\n");
      out.write("    <p class=\"mb-1\">\n");
      out.write("        <i class=\"fa fa-map-marker-alt\"></i>\n");
      out.write("        ");
      out.print( rs.getString("location") );
      out.write(" |\n");
      out.write("\n");
      out.write("        <i class=\"fa fa-money-bill\"></i>\n");
      out.write("        ");
      out.print( rs.getString("salary") );
      out.write("\n");
      out.write("    </p>\n");
      out.write("\n");
      out.write("    <p>");
      out.print( rs.getString("description") );
      out.write("</p>\n");
      out.write("\n");
      out.write("    <form action=\"ApplyJobServlet\" method=\"post\">\n");
      out.write("        <input type=\"hidden\" name=\"job_id\" value=\"");
      out.print( rs.getInt("id") );
      out.write("\">\n");
      out.write("        <button class=\"btn btn-success btn-sm\">\n");
      out.write("            <i class=\"fa fa-paper-plane\"></i> Apply\n");
      out.write("        </button>\n");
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
