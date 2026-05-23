package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class postjob_jsp extends org.apache.jasper.runtime.HttpJspBase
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
String role = (String) session.getAttribute("role");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

if(role == null || !role.equals("recruiter")){
    response.sendRedirect("home.jsp");
    return;
}

      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <title>Post Job</title>\n");
      out.write("\n");
      out.write("    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css\" rel=\"stylesheet\">\n");
      out.write("\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            background: linear-gradient(to right, #74ebd5, #ACB6E5);\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<nav class=\"navbar navbar-dark bg-dark px-3\">\n");
      out.write("    <a class=\"navbar-brand text-white\" href=\"home.jsp\">JobPortal</a>\n");
      out.write("</nav>\n");
      out.write("\n");
      out.write("<div class=\"container d-flex justify-content-center align-items-center\" style=\"height:90vh;\">\n");
      out.write("\n");
      out.write("    <div class=\"card p-4 shadow\" style=\"width:500px;\">\n");
      out.write("\n");
      out.write("        <h3 class=\"text-center mb-3\">Post a Job</h3>\n");
      out.write("\n");
      out.write("        <form action=\"PostJobServlet\" method=\"post\">\n");
      out.write("\n");
      out.write("            <input class=\"form-control mb-3\" type=\"text\" name=\"title\" placeholder=\"Job Title\" required>\n");
      out.write("\n");
      out.write("            <textarea class=\"form-control mb-3\" name=\"description\" placeholder=\"Job Description\" required></textarea>\n");
      out.write("\n");
      out.write("            <input class=\"form-control mb-3\" type=\"text\" name=\"company\" placeholder=\"Company\" required>\n");
      out.write("\n");
      out.write("            <input class=\"form-control mb-3\" type=\"text\" name=\"location\" placeholder=\"Location\" required>\n");
      out.write("\n");
      out.write("            <input class=\"form-control mb-3\" type=\"text\" name=\"salary\" placeholder=\"Salary\" required>\n");
      out.write("\n");
      out.write("            <button class=\"btn btn-warning w-100\">Post Job</button>\n");
      out.write("\n");
      out.write("        </form>\n");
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
