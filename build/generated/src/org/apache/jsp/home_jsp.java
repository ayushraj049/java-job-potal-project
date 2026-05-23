package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class home_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write('\n');
      out.write('\n');

String user = (String) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <title>Home</title>\n");
      out.write("\n");
      out.write("    <!-- Bootstrap -->\n");
      out.write("    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css\" rel=\"stylesheet\">\n");
      out.write("\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            background: linear-gradient(to right, #74ebd5, #ACB6E5);\n");
      out.write("        }\n");
      out.write("        .card:hover {\n");
      out.write("            transform: scale(1.05);\n");
      out.write("            transition: 0.3s;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<!-- ✅ NAVBAR -->\n");
      out.write("<nav class=\"navbar navbar-dark bg-dark px-3\">\n");
      out.write("    <a class=\"navbar-brand text-white\" href=\"#\">JobPortal</a>\n");
      out.write("\n");
      out.write("    <div>\n");
      out.write("        <a href=\"jobs.jsp\" class=\"btn btn-outline-light btn-sm\">Jobs</a>\n");
      out.write("        <a href=\"appliedJobs.jsp\" class=\"btn btn-outline-light btn-sm\">Applied</a>\n");
      out.write("        <a href=\"myJobs.jsp\" class=\"btn btn-outline-light btn-sm\">My Jobs</a>\n");
      out.write("        <a href=\"LogoutServlet\" class=\"btn btn-danger btn-sm\">Logout</a>\n");
      out.write("    </div>\n");
      out.write("</nav>\n");
      out.write("\n");
      out.write("<!-- ✅ MAIN DASHBOARD -->\n");
      out.write("<div class=\"container mt-5 text-center\">\n");
      out.write("\n");
      out.write("    <h1 class=\"text-dark\">Welcome, ");
      out.print( user );
      out.write(" 👋</h1>\n");
      out.write("    <p class=\"text-muted\">Find your dream job or hire talent 🚀</p>\n");
      out.write("\n");
      out.write("    <div class=\"row mt-4\">\n");
      out.write("\n");
      out.write("        <div class=\"col-md-4\">\n");
      out.write("            <div class=\"card p-4 shadow\">\n");
      out.write("                <h4>💼 Jobs</h4>\n");
      out.write("                <p>Browse available jobs</p>\n");
      out.write("                <a href=\"jobs.jsp\" class=\"btn btn-primary\">View Jobs</a>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <div class=\"col-md-4\">\n");
      out.write("            <div class=\"card p-4 shadow\">\n");
      out.write("                <h4>📄 Applications</h4>\n");
      out.write("                <p>Check applied jobs</p>\n");
      out.write("                <a href=\"appliedJobs.jsp\" class=\"btn btn-info\">My Applications</a>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <div class=\"col-md-4\">\n");
      out.write("            <div class=\"card p-4 shadow\">\n");
      out.write("                <h4>📝 Post Job</h4>\n");
      out.write("                <p>Post a new job</p>\n");
      out.write("                <a href=\"postjob.jsp\" class=\"btn btn-warning\">Post Job</a>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("    </div>\n");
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
