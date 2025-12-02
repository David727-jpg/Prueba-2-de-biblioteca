package org.apache.jsp.admin;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class dashboard_jsp extends org.apache.jasper.runtime.HttpJspBase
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

    String usuarioTipo = (String) session.getAttribute("usuarioTipo");
    if (usuarioTipo == null || !"ADMINISTRADOR".equals(usuarioTipo)) {
        response.sendRedirect("../login.jsp");
        return;
    }

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"es\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>Panel de Administracion - Biblioteca UDB</title>\n");
      out.write("    <link rel=\"stylesheet\" href=\"../css/estilos.css\">\n");
      out.write("    <style>\n");
      out.write("        .dashboard {\n");
      out.write("            padding: 2rem 0;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .welcome-banner {\n");
      out.write("            background: linear-gradient(135deg, #2c3e50, #3498db);\n");
      out.write("            color: white;\n");
      out.write("            padding: 2rem;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            margin-bottom: 2rem;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .stats-grid {\n");
      out.write("            display: grid;\n");
      out.write("            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));\n");
      out.write("            gap: 1.5rem;\n");
      out.write("            margin-bottom: 2rem;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .stat-card {\n");
      out.write("            background: white;\n");
      out.write("            padding: 1.5rem;\n");
      out.write("            border-radius: 8px;\n");
      out.write("            text-align: center;\n");
      out.write("            box-shadow: 0 2px 5px rgba(0,0,0,0.1);\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .stat-number {\n");
      out.write("            font-size: 2.5rem;\n");
      out.write("            font-weight: bold;\n");
      out.write("            color: #2c3e50;\n");
      out.write("            margin-bottom: 0.5rem;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .stat-label {\n");
      out.write("            color: #7f8c8d;\n");
      out.write("            font-size: 0.9rem;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .modules-grid {\n");
      out.write("            display: grid;\n");
      out.write("            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));\n");
      out.write("            gap: 1.5rem;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .module-card {\n");
      out.write("            background: white;\n");
      out.write("            padding: 2rem;\n");
      out.write("            border-radius: 8px;\n");
      out.write("            text-align: center;\n");
      out.write("            box-shadow: 0 2px 5px rgba(0,0,0,0.1);\n");
      out.write("            transition: transform 0.3s;\n");
      out.write("            text-decoration: none;\n");
      out.write("            color: inherit;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .module-card:hover {\n");
      out.write("            transform: translateY(-5px);\n");
      out.write("            text-decoration: none;\n");
      out.write("            color: inherit;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .module-icon {\n");
      out.write("            font-size: 3rem;\n");
      out.write("            margin-bottom: 1rem;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .logout-btn {\n");
      out.write("            background: #e74c3c;\n");
      out.write("            color: white;\n");
      out.write("            border: none;\n");
      out.write("            padding: 0.5rem 1rem;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            cursor: pointer;\n");
      out.write("            margin-left: 1rem;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <header>\n");
      out.write("        <div class=\"container\">\n");
      out.write("            <h1>Panel de Administracion</h1>\n");
      out.write("            <nav>\n");
      out.write("                <span>Bienvenido, ");
      out.print( session.getAttribute("usuarioNombre") );
      out.write("</span>\n");
      out.write("                <a href=\"../publico/index.html\">Sitio Publico</a>\n");
      out.write("                <form action=\"../LogoutServlet\" method=\"post\" style=\"display: inline;\">\n");
      out.write("                    <button type=\"submit\" class=\"logout-btn\">Cerrar Sesion</button>\n");
      out.write("                </form>\n");
      out.write("            </nav>\n");
      out.write("        </div>\n");
      out.write("    </header>\n");
      out.write("\n");
      out.write("    <main class=\"container\">\n");
      out.write("        <div class=\"dashboard\">\n");
      out.write("            <div class=\"welcome-banner\">\n");
      out.write("                <h2>Bienvenido al Sistema de Administracion</h2>\n");
      out.write("                <p>Gestiona todos los aspectos de la biblioteca desde este panel central.</p>\n");
      out.write("            </div>\n");
      out.write("            \n");
      out.write("            <div class=\"stats-grid\">\n");
      out.write("                <div class=\"stat-card\">\n");
      out.write("                    <div class=\"stat-number\" id=\"total-ejemplares\">--</div>\n");
      out.write("                    <div class=\"stat-label\">Total de Ejemplares</div>\n");
      out.write("                </div>\n");
      out.write("                <div class=\"stat-card\">\n");
      out.write("                    <div class=\"stat-number\" id=\"total-usuarios\">--</div>\n");
      out.write("                    <div class=\"stat-label\">Usuarios Registrados</div>\n");
      out.write("                </div>\n");
      out.write("                <div class=\"stat-card\">\n");
      out.write("                    <div class=\"stat-number\" id=\"prestamos-activos\">--</div>\n");
      out.write("                    <div class=\"stat-label\">Prestamos Activos</div>\n");
      out.write("                </div>\n");
      out.write("                <div class=\"stat-card\">\n");
      out.write("                    <div class=\"stat-number\" id=\"mora-total\">$0.00</div>\n");
      out.write("                    <div class=\"stat-label\">Mora Pendiente</div>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("            \n");
      out.write("            <div class=\"modules-grid\">\n");
      out.write("                <a href=\"gestion-ejemplares.jsp\" class=\"module-card\">\n");
      out.write("                    <div class=\"module-icon\"></div>\n");
      out.write("                    <h3>Gestion de Ejemplares</h3>\n");
      out.write("                    <p>Agregar, editar y administrar todos los materiales de la biblioteca</p>\n");
      out.write("                </a>\n");
      out.write("                \n");
      out.write("                <a href=\"gestion-usuarios.jsp\" class=\"module-card\">\n");
      out.write("                    <div class=\"module-icon\"></div>\n");
      out.write("                    <h3>Gestion de Usuarios</h3>\n");
      out.write("                    <p>Administrar alumnos, profesores y otros usuarios del sistema</p>\n");
      out.write("                </a>\n");
      out.write("                \n");
      out.write("                <a href=\"gestion-prestamos.jsp\" class=\"module-card\">\n");
      out.write("                    <div class=\"module-icon\"></div>\n");
      out.write("                    <h3>Control de Prestamos</h3>\n");
      out.write("                    <p>Gestionar prestamos, devoluciones y calcular moras</p>\n");
      out.write("                </a>\n");
      out.write("                \n");
      out.write("                <a href=\"configuracion.jsp\" class=\"module-card\">\n");
      out.write("                    <div class=\"module-icon\"></div>\n");
      out.write("                    <h3>Configuracion</h3>\n");
      out.write("                    <p>Configurar limites de prestamos, moras y parametros del sistema</p>\n");
      out.write("                </a>\n");
      out.write("                \n");
      out.write("                <a href=\"reportes.jsp\" class=\"module-card\">\n");
      out.write("                    <div class=\"module-icon\"></div>\n");
      out.write("                    <h3>Reportes y Estadisticas</h3>\n");
      out.write("                    <p>Generar reportes de uso y estadisticas de la biblioteca</p>\n");
      out.write("                </a>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("    </main>\n");
      out.write("\n");
      out.write("    <footer>\n");
      out.write("        <div class=\"container\">\n");
      out.write("            <p>&copy; 2024 Biblioteca Universidad Don Bosco - Panel de Administracion</p>\n");
      out.write("        </div>\n");
      out.write("    </footer>\n");
      out.write("\n");
      out.write("    <script>\n");
      out.write("        console.log(\"Panel de administracion cargado\");\n");
      out.write("    </script>\n");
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
