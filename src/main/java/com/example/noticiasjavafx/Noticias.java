package com.example.noticiasjavafx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;

import java.io.InputStream;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javafx.scene.image.ImageView;
import javafx.scene.image.Image;

public class Noticias {


    @FXML
    private Button btn_accion;

    @FXML
    private Button btn_add_favorito;

    @FXML
    private Label lbl_autor;

    @FXML
    private Label lbl_autor_value;

    @FXML
    private Label lbl_fecha;

    @FXML
    private Label lbl_fecha_value;

    @FXML
    private Label lbl_noticias;

    @FXML
    private Label lbl_tema;

    @FXML
    private Label lbl_tema_value;

    @FXML
    private Label lbl_tittle_noticia;

    @FXML
    private Label lbl_titulares;

    @FXML
    private ListView<Noticia> list_favoritos;

    @FXML
    private TextArea txt_area_contenido_noticia;

    @FXML
    private Label lbl_sin_noticias_favoritas;

    @FXML
    private ImageView img_noticia;

    public ArrayList<Noticia> ListaNoticias = new ArrayList<>();

    public void ListarNoticias() {
        Conexion conexion = new Conexion();
        ListaNoticias.clear();

        String sql = "SELECT N.idNoticia,N.Titulo,CONCAT(A.NombreAutor,' ',A.ApellidoAutor) as NombreAutor,N.FechaNoticia,T.TipoTema,N.Descripcion as Descripcion, N.Imagen as RutaImagen FROM Temas T INNER JOIN Noticias N ON T.idTema=N.idTema INNER JOIN Autores A ON N.idAutor=A.idAutor;";

        try {
            Statement Instruccion = conexion.getConnection().createStatement();
            ResultSet Resultados = Instruccion.executeQuery(sql);

            while (Resultados.next()) {
                Noticia NoticiaActual = new Noticia(
                        Resultados.getInt("idNoticia"),
                        Resultados.getString("Titulo"),
                        Resultados.getString("NombreAutor"),
                        Resultados.getString("FechaNoticia"),
                        Resultados.getString("TipoTema"),
                        Resultados.getString("Descripcion"),
                        Resultados.getString("RutaImagen")
                        );
                ListaNoticias.add(NoticiaActual);
            }
            ;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        conexion.Close();
    }

    public void LlenarListview() {
        list_favoritos.getItems().clear();

        for (int i = 0; i < ListaNoticias.size(); i++) {
            Noticia NoticiaActual = ListaNoticias.get(i);

            list_favoritos.getItems().add(NoticiaActual);
        }
    }

    public void MostrarDatoNoticia() {

        Noticia Seleccionada = list_favoritos.getSelectionModel().getSelectedItem();

        if (Seleccionada == null) {
            return;
        }

        String Ruta = "/image Noticias/" + Seleccionada.Imagen;

        InputStream archivo = getClass().getResourceAsStream(Ruta);

        if (archivo != null) {
            img_noticia.setImage(new Image(archivo));
            img_noticia.setVisible(true);
        }
        else {
            img_noticia.setImage(null);
        }


        lbl_tittle_noticia.setVisible(true);
        lbl_tittle_noticia.setText(Seleccionada.Titulo);
        lbl_autor.setVisible(true);
        lbl_autor_value.setText(Seleccionada.NombreAutor);
        lbl_autor_value.setVisible(true);
        lbl_fecha.setVisible(true);
        lbl_fecha_value.setText(Seleccionada.FechaNoticia);
        lbl_fecha_value.setVisible(true);
        lbl_tema.setVisible(true);
        lbl_tema_value.setText(Seleccionada.TipoTema);
        lbl_tema_value.setVisible(true);
        txt_area_contenido_noticia.setVisible(true);
        txt_area_contenido_noticia.setText(Seleccionada.Descripcion);
        txt_area_contenido_noticia.setWrapText(true);
        boolean agregar = PuedeAgregarse(Seleccionada);
        btn_add_favorito.setVisible(true);
        if (agregar == false) {
            btn_add_favorito.setDisable(true);
        }
        else {
            btn_add_favorito.setDisable(false);
        }
    }

    public boolean PuedeAgregarse(Noticia NoticiaAgregar) {

        boolean respuesta = true;

        Conexion conexion = new Conexion();

        String sql = "SELECT idNoticia FROM NoticiasFavoritas WHERE idNoticia=?;";

        try {

            PreparedStatement Instrunccion = conexion.getConnection().prepareStatement(sql);

            Instrunccion.setInt(1,NoticiaAgregar.IdNoticia);
            ResultSet Resultado = Instrunccion.executeQuery();

            if (Resultado.next()) {
                respuesta= false;
                conexion.Close();
                return respuesta;
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        conexion.Close();
        return respuesta;
    }


    @FXML
    public void AgregarFavoritos() {

        Conexion conexion = new Conexion();

        Noticia NoticiaSeleccionada = list_favoritos.getSelectionModel().getSelectedItem();

        String sql = "INSERT INTO NoticiasFavoritas(idNoticia) VALUES(?);";

        try {
            PreparedStatement Instrunccion = conexion.getConnection().prepareStatement(sql);

            Instrunccion.setInt(1,NoticiaSeleccionada.IdNoticia);
            Instrunccion.executeUpdate();
            System.out.println("Insertando Noticia " + NoticiaSeleccionada.Titulo + " en Favoritos");

            // list_favoritos.getItems().remove(NoticiaSeleccionada);
            // ListaNoticias.remove(NoticiaSeleccionada);

            btn_add_favorito.setDisable(true);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Finaliza Inserccion Correctamente");

        conexion.Close();
    }

    public void BorrarLabels() {
        lbl_sin_noticias_favoritas.setVisible(false);
        lbl_tittle_noticia.setVisible(false);
        lbl_tittle_noticia.setText("");
        lbl_autor.setVisible(false);
        lbl_autor_value.setVisible(false);
        lbl_autor_value.setText("");
        lbl_fecha.setVisible(false);
        lbl_fecha_value.setVisible(false);
        lbl_fecha_value.setText("");
        lbl_tema.setVisible(false);
        lbl_tema_value.setVisible(false);
        lbl_tema_value.setText("");
        txt_area_contenido_noticia.setVisible(false);
        txt_area_contenido_noticia.setText("");
        btn_add_favorito.setVisible(false);
        img_noticia.setVisible(false);
        img_noticia.setImage(null);

    }

    @FXML
    public void MostrarFavoritosoTodos() {
        String TextBottonActual = btn_accion.getText();
        if (TextBottonActual.equals("Mostrar Favoritos")) {
            list_favoritos.getItems().clear();
            ListaNoticias.clear();
            BorrarLabels();
            btn_accion.setText("Mostrar Todo");
            Conexion  conexion = new Conexion();

            String sql = "SELECT N.idNoticia,N.Titulo,CONCAT(A.NombreAutor,' ',A.ApellidoAutor) as NombreAutor,N.FechaNoticia,T.TipoTema,N.Descripcion as Descripcion,N.Imagen as RutaImagen FROM Temas T INNER JOIN Noticias N ON T.idTema=N.idTema INNER JOIN Autores A ON N.idAutor=A.idAutor WHERE N.idNoticia IN (SELECT idNoticia FROM NoticiasFavoritas)";

            try {
                PreparedStatement Instrunccion = conexion.getConnection().prepareStatement(sql);
                ResultSet Resultados = Instrunccion.executeQuery();
                 while (Resultados.next()) {
                        Noticia NoticiaFavoritaActual = new Noticia(
                            Resultados.getInt("idNoticia"),
                            Resultados.getString("Titulo"),
                            Resultados.getString("NombreAutor"),
                            Resultados.getString("FechaNoticia"),
                            Resultados.getString("TipoTema"),
                            Resultados.getString("Descripcion"),
                            Resultados.getString("RutaImagen")
                        );
                        ListaNoticias.add(NoticiaFavoritaActual);
                    };
                 if (ListaNoticias.isEmpty()) {
                    lbl_sin_noticias_favoritas.setVisible(true);
                 }
                else {
                    lbl_sin_noticias_favoritas.setVisible(false);
                }
            }
            catch (SQLException e) {
                throw  new RuntimeException(e);
            }

            conexion.Close();
            LlenarListview();
        }
        else if (TextBottonActual.equals("Mostrar Todo")) {
            ListarNoticias();
            LlenarListview();
            BorrarLabels();
            btn_accion.setText("Mostrar Favoritos");
        }
    }

    @FXML
    public void initialize() {
        // InsertarAutores();
        // InsertarTemas();
        // InsertarNoticias();
        img_noticia.setVisible(false);
        lbl_sin_noticias_favoritas.setVisible(false);
        lbl_tittle_noticia.setVisible(false);
        lbl_autor.setVisible(false);
        lbl_autor_value.setVisible(false);
        lbl_fecha.setVisible(false);
        lbl_fecha_value.setVisible(false);
        lbl_tema.setVisible(false);
        lbl_tema_value.setVisible(false);
        txt_area_contenido_noticia.setVisible(false);
        btn_add_favorito.setVisible(false);
        ListarNoticias();
        LlenarListview();
        list_favoritos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, nueva)->{MostrarDatoNoticia();});
    }

    public void InsertarAutores() {
        Conexion conexion = new Conexion();

        int[] IdAutores = {1,2,3,4,5};
        String[] NombresAutores = {"Josue Elias","Armando Gutierrez","Jose Manuel","Walter Eduardo","Adelino Alberto"};
        String[] ApellidosAutores = {"Padilla Hernandez","Fernandez Villa","Carias Barneond","Lemus Solis","Poroj Pedroza"};

        String sql = "INSERT INTO Autores(idAutor,NombreAutor,ApellidoAutor) VALUES(?,?,?);";

        try {
            PreparedStatement Instrunccion = conexion.getConnection().prepareStatement(sql);

            for (int i=0;i<IdAutores.length;i++) {

                Instrunccion.setInt(1,IdAutores[i]);
                Instrunccion.setString(2,NombresAutores[i]);
                Instrunccion.setString(3,ApellidosAutores[i]);
                Instrunccion.executeUpdate();
                System.out.println( (i+1)+ ") " + "Insertando en la Tabla Autores el Autor: " + NombresAutores[i] + " " + ApellidosAutores[i]);
            }

            System.out.println("Inserccion de Autores Corectamente");
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        conexion.Close();
    }

    public void InsertarTemas() {
        Conexion conexion = new Conexion();

        int[] IdTema = {1,2,3,4,5,6};
        String[] TipoTema = {"Política","Economía","Deportes","Tecnología","Salud","Educación"};


        String sql = "INSERT INTO Temas(idTema,TipoTema) VALUES(?,?);";

        try {
            PreparedStatement Instrunccion = conexion.getConnection().prepareStatement(sql);

            for (int i=0;i<IdTema.length;i++) {
                Instrunccion.setInt(1,IdTema[i]);
                Instrunccion.setString(2,TipoTema[i]);
                Instrunccion.executeUpdate();
                System.out.println( (i+1) +  ") " + "Insertando en la Tabla Temas el Tema: " + TipoTema[i]);
            }

            System.out.println("Inserccion de Temas Corectamente");
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        conexion.Close();
    }

    public void InsertarNoticias() {

        Conexion conexion = new Conexion();

        int[] IdNoticia = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30};
        String[] Titulos = {"Congreso aprueba nueva ley de transparencia en compras públicas","Municipalidades recibirán más presupuesto para obras locales","Inicia consulta pública sobre reforma educativa","Diputados debaten ampliar el horario de atención en oficinas públicas","Gobierno lanza plataforma digital para trámites de identificación","Exportaciones de café crecen un 12 % este año","Pequeñas empresas podrán acceder a créditos con tasa preferencial","Inflación se mantiene estable durante el último trimestre","Remesas alcanzan cifra récord en el año","Comercio electrónico duplica sus ventas en dos años","Selección nacional sub-20 clasifica al torneo regional","Atleta local gana medalla de oro en marcha","Inauguran nuevo complejo deportivo para jóvenes","Liga nacional de fútbol anuncia cambios en su calendario","Maratón de la ciudad reúne a más de 5,000 corredores","Universidades abren carreras enfocadas en inteligencia artificial","Lanzan aplicación para reportar baches en la ciudad","Aumenta la cobertura de internet en zonas rurales","Expertos advierten sobre aumento de estafas por mensajes de texto","Estudiantes crean robot que clasifica residuos reciclables","Inicia jornada nacional de vacunación contra la influenza","Hospital público estrena unidad de atención pediátrica","Recomiendan aumentar el consumo de agua durante la temporada de calor","Campaña promueve la salud mental en los centros de trabajo","Aumentan las donaciones de sangre tras campaña en redes sociales","Escuelas públicas recibirán computadoras para sus laboratorios","Amplían el programa de becas para estudiantes universitarios","Maestros participan en capacitación sobre enseñanza digital","Inician inscripciones para el nuevo ciclo escolar","Biblioteca municipal lanza programa de lectura para niños"};
        int[] IdAutor = {1,3,2,4,5,1,2,3,4,5,1,2,3,4,5,2,3,4,5,1,3,4,1,4,1,2,3,4,4,5};
        int[] IdTema = {1,1,1,1,1,2,2,2,2,2,3,3,3,3,3,4,4,4,4,4,5,5,5,5,5,6,6,6,6,6};
        String[] Descripciones = {"El Congreso aprobó con mayoría una ley que obliga a todas las instituciones del Estado a publicar en línea sus contratos y compras. La iniciativa busca facilitar la fiscalización ciudadana y reducir la corrupción. Las instituciones tendrán seis meses para adaptar sus sistemas.","Un nuevo acuerdo aumentará en un 15 % los fondos que reciben las municipalidades para proyectos de infraestructura. Los alcaldes podrán usar el recurso en calles, drenajes y escuelas. El acuerdo entrará en vigor a partir del próximo año fiscal.","El Ministerio de Educación abrió una consulta en línea para que padres, maestros y estudiantes opinen sobre la propuesta de reforma educativa. Las sugerencias se recibirán durante un mes y se presentarán en un informe final. Las autoridades invitaron a la población a participar.","Una comisión del Congreso analiza una propuesta para que las oficinas públicas atiendan también los sábados. Quienes la apoyan dicen que facilitaría los trámites a quienes trabajan entre semana. Otros advierten que se necesitaría más personal y presupuesto.","Los ciudadanos ya pueden agendar citas y dar seguimiento a sus trámites de identificación desde una nueva plataforma web. Según las autoridades, esto reducirá las filas y el tiempo de espera en las oficinas. La plataforma también estará disponible como aplicación móvil.","Las exportaciones de café registraron un aumento del 12 % en comparación con el año anterior, impulsadas por la demanda internacional de cafés especiales. Los productores destacan la calidad del grano de altura. Sin embargo, advierten sobre el alza en los costos de fertilizantes.","Un nuevo programa de financiamiento ofrecerá créditos con intereses más bajos a pequeñas y medianas empresas. El objetivo es impulsar el emprendimiento y la generación de empleo. Los interesados podrán aplicar en bancos del sistema a partir del próximo mes.","Los datos más recientes muestran que la inflación se mantuvo dentro del rango esperado durante el último trimestre. Los precios de los alimentos tuvieron un ligero aumento, compensado por la baja en los combustibles. Los analistas prevén estabilidad para los próximos meses.","El envío de dinero desde el extranjero alcanzó una cifra récord este año. Las remesas son una de las principales fuentes de ingreso para muchas familias. Expertos recomiendan programas de educación financiera para aprovechar mejor estos recursos.","Las compras en línea se duplicaron en los últimos dos años, según un estudio del sector comercial. Cada vez más negocios locales ofrecen sus productos en redes sociales y tiendas virtuales. El pago con tarjeta y las billeteras digitales son los métodos más usados.","La selección sub-20 consiguió su clasificación al torneo regional tras vencer 2-1 en un partido muy disputado. Los goles llegaron en el segundo tiempo y el equipo mostró una gran recuperación. El entrenador destacó la disciplina de los jóvenes jugadores.","Una atleta nacional conquistó la medalla de oro en la prueba de 20 kilómetros marcha de un campeonato internacional. Con su resultado, mejoró su marca personal y se acerca a la clasificación olímpica. A su regreso fue recibida por familiares y aficionados.","Un nuevo complejo deportivo abrió sus puertas con canchas de fútbol, baloncesto y una pista de atletismo. El espacio será gratuito para estudiantes de escuelas públicas. Los organizadores esperan que fomente la actividad física y aleje a los jóvenes de riesgos.","La liga nacional de fútbol informó que el torneo de apertura iniciará dos semanas antes de lo previsto. El cambio busca evitar que los partidos coincidan con la temporada de lluvias. Los equipos ya comenzaron su pretemporada.","Más de 5,000 personas participaron en la maratón anual de la ciudad, que incluyó recorridos de 5, 10 y 42 kilómetros. El evento contó con categorías para niños y adultos mayores. Lo recaudado en las inscripciones se donará a un hospital infantil.","Varias universidades anunciaron nuevas carreras técnicas y de licenciatura enfocadas en inteligencia artificial y ciencia de datos. Los programas incluyen prácticas en empresas del sector. La demanda de profesionales en estas áreas sigue creciendo.","Una nueva aplicación móvil permite a los vecinos tomar una foto de un bache y enviarla con su ubicación a la municipalidad. El reporte llega directamente al departamento de obras. En su primera semana se recibieron más de 800 reportes.","Un proyecto de conectividad llevó internet a más de 200 comunidades rurales este año. Las escuelas de esas comunidades ahora pueden acceder a clases y recursos en línea. La meta es duplicar la cobertura en los próximos dos años.","Especialistas en ciberseguridad alertaron sobre un aumento de mensajes falsos que suplantan a bancos y empresas de envíos. Recomiendan no abrir enlaces sospechosos ni compartir códigos de verificación. Ante cualquier duda, se aconseja comunicarse directamente con la institución.","Un grupo de estudiantes de bachillerato diseñó un robot capaz de separar plástico, papel y metal usando sensores y una cámara. El proyecto ganó el primer lugar en una feria científica nacional. Los jóvenes buscan apoyo para instalarlo en su escuela.","El Ministerio de Salud inició una jornada de vacunación contra la influenza en centros de salud de todo el país. La vacuna es gratuita y se recomienda especialmente para niños, adultos mayores y personas con enfermedades crónicas. La jornada durará un mes.","Un hospital público inauguró una nueva unidad pediátrica con 40 camas y equipo moderno. Con esta ampliación se espera reducir el tiempo de espera para la atención de niños. El personal médico recibió capacitación especial para la nueva área.","Las autoridades de salud recomendaron beber al menos dos litros de agua al día durante la temporada de calor. También aconsejan evitar la exposición al sol al mediodía y usar ropa ligera. Los niños y adultos mayores son los más vulnerables a la deshidratación.","Una nueva campaña invita a las empresas a crear espacios de apoyo emocional para sus colaboradores. La iniciativa incluye talleres sobre manejo del estrés y pausas activas. Los organizadores destacan que la salud mental es tan importante como la física.","Una campaña en redes sociales logró duplicar las donaciones de sangre en el banco nacional durante el último mes. Las autoridades agradecieron la respuesta de la población. Recuerdan que una sola donación puede ayudar hasta a tres personas.","Un programa del Ministerio de Educación entregará computadoras portátiles a más de 300 escuelas públicas este año. Los equipos se usarán en clases de computación y para que los estudiantes hagan investigaciones en línea. Los docentes recibirán capacitación para aprovecharlos al máximo.","El programa nacional de becas aumentará el número de beneficiados para el próximo ciclo. Las becas cubren la inscripción, las mensualidades y un apoyo para materiales. Los aspirantes deben tener un buen promedio y demostrar necesidad económica.","Más de 2,000 maestros participaron en un curso sobre el uso de plataformas digitales en el aula. Aprendieron a crear clases interactivas, evaluaciones en línea y material multimedia. Los participantes recibirán un diploma al finalizar el programa.","Las autoridades educativas anunciaron que las inscripciones para el próximo ciclo escolar ya están abiertas. Los padres pueden realizar el trámite en línea o directamente en los centros educativos. Se recomienda no dejarlo para última hora, para evitar filas.","La biblioteca municipal inició un programa gratuito de lectura para niños de 6 a 12 años. Cada sábado habrá cuentacuentos, talleres de escritura y préstamo de libros. El objetivo es fomentar el hábito de la lectura desde temprana edad."};
        String[] FechaNoticia = {"2021-03-14 08:15:00", "2019-07-22 10:30:00", "2024-01-09 14:45:00", "2022-10-03 09:00:00", "2026-05-18 16:20:00", "2020-02-27 07:40:00", "2023-08-11 11:10:00", "2025-04-05 13:25:00", "2018-11-30 15:50:00", "2022-06-21 08:05:00","2024-09-16 18:30:00", "2019-12-01 20:15:00", "2021-05-08 09:45:00", "2026-02-12 12:00:00", "2023-03-26 07:30:00","2025-10-19 10:00:00", "2020-06-04 14:20:00", "2022-12-15 16:35:00", "2018-04-23 11:50:00", "2026-08-07 09:10:00","2023-11-02 08:00:00", "2021-09-28 13:15:00", "2019-01-17 10:40:00", "2024-07-31 17:05:00", "2020-10-10 12:30:00","2025-01-20 09:20:00", "2018-08-29 15:00:00", "2022-02-06 11:35:00", "2026-11-13 14:10:00", "2021-07-04 08:45:00"};

        String sql = "INSERT INTO Noticias(idNoticia,Titulo,idAutor,idTema,Descripcion,FechaNoticia) VALUES(?,?,?,?,?,?);";

        try {
            PreparedStatement Instruccion = conexion.getConnection().prepareStatement(sql);

            for (int i=0;i< IdNoticia.length;i++) {
                Instruccion.setInt(1,IdNoticia[i]);
                Instruccion.setString(2,Titulos[i]);
                Instruccion.setInt(3,IdAutor[i]);
                Instruccion.setInt(4,IdTema[i]);
                Instruccion.setString(5,Descripciones[i]);
                Instruccion.setString(6,FechaNoticia[i]);
                Instruccion.executeUpdate();

                System.out.println((i+1) + ") " + "Insertando en la tabla Noticias la notica: " + Titulos[i]);
            }
            System.out.println("Finalizando Inserccion de los Datos");
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        conexion.Close();
    }

}
