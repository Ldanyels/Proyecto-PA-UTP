<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@page import="modelo.Perfil"%>

<% 
    Perfil perfil=new Perfil("Resources/imgs/foto Damiel.jpeg", "Daniel","49095158",32,"reseña aqui------");
%>



<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link href="Resources/Css/Styles.css" rel="stylesheet" type="text/css"/>

    </head>
    <body>
        <div class="fond">
            <table>
                <tr>
                    <th>
                        <img src="<%=perfil.getFoto()%>" width="50" alt="" class="foro"/>
                    </th>

                </tr>
                <tr>
                    <th>Nombre:</th>
                    <td><%=perfil.getNombre()%></td>
                </tr>
                <tr>
                    <th>DNI:</th>
                    <td><%=perfil.getDni()%></td>
                </tr>
                <tr>
                    <th>Edad:</th>
                    <td><%=perfil.getEdad()%></td>
                </tr>
                <tr>
                    <th>Reseña:</th>
                    <td><p><%=perfil.getReseña()%></p></td>
                </tr>

            </table>
        </div>
    </body>
</html>
