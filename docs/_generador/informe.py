# -*- coding: utf-8 -*-
"""Genera el Informe del Laboratorio 07 (Refactoring y TDD) en PDF."""
import os
from fpdf import FPDF
from fpdf.fonts import FontFace

BASE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
IMG = os.path.join(BASE, "img")
OUT = os.path.join(BASE, "Informe_Laboratorio07.pdf")

NOMBRE = os.environ.get("NOMBRE", "[ ESCRIBE TU NOMBRE AQUI ]")
FECHA = os.environ.get("FECHA", "13/06/2026")
SEMESTRE = os.environ.get("SEMESTRE", "VI")
PERIODO = os.environ.get("PERIODO", "2026-1")
UNIVERSIDAD = "Universidad Catolica San Pablo"

FONT_DIR = "/usr/share/fonts/truetype/dejavu"

AZUL = (32, 64, 110)
AZUL_CLARO = (231, 238, 248)
GRIS = (90, 90, 90)
VERDE = (30, 110, 60)
ROJO = (170, 40, 40)
REPO_URL = "https://github.com/jarbit8/Software-1"


class Informe(FPDF):
    def __init__(self):
        super().__init__()
        self.add_font("DejaVu", "", os.path.join(FONT_DIR, "DejaVuSans.ttf"))
        self.add_font("DejaVu", "B", os.path.join(FONT_DIR, "DejaVuSans-Bold.ttf"))
        self.add_font("DejaVu", "I", os.path.join(FONT_DIR, "DejaVuSans.ttf"))
        self.add_font("Mono", "", os.path.join(FONT_DIR, "DejaVuSansMono.ttf"))
        self.set_auto_page_break(True, margin=20)
        self.cover = False

    def header(self):
        if self.cover or self.page_no() == 1:
            return
        self.set_font("DejaVu", "", 8)
        self.set_text_color(*GRIS)
        self.cell(0, 6, "Ingenieria de Software II  -  Laboratorio 07: Refactoring y TDD",
                  align="L")
        self.cell(0, 6, "D.Sc. Edgar Sarmiento Calisaya", align="R", new_x="LMARGIN", new_y="NEXT")
        self.set_draw_color(*AZUL)
        self.set_line_width(0.4)
        self.line(self.l_margin, 18, self.w - self.r_margin, 18)
        self.ln(6)

    def footer(self):
        if self.page_no() == 1:
            return
        self.set_y(-15)
        self.set_font("DejaVu", "", 8)
        self.set_text_color(*GRIS)
        self.cell(0, 10, f"Pagina {self.page_no()}", align="C")


pdf = Informe()
EPW = pdf.epw  # ancho util


# ---------- helpers ----------
def h1(num, txt):
    pdf.ln(2)
    pdf.set_font("DejaVu", "B", 14)
    pdf.set_text_color(*AZUL)
    pdf.multi_cell(0, 8, f"{num}. {txt}", new_x="LMARGIN", new_y="NEXT")
    pdf.set_draw_color(*AZUL)
    pdf.set_line_width(0.2)
    pdf.line(pdf.l_margin, pdf.get_y(), pdf.w - pdf.r_margin, pdf.get_y())
    pdf.ln(2)


def h2(txt):
    pdf.ln(1)
    pdf.set_font("DejaVu", "B", 11)
    pdf.set_text_color(*VERDE)
    pdf.multi_cell(0, 6, txt, new_x="LMARGIN", new_y="NEXT")
    pdf.set_text_color(0, 0, 0)


def body(txt):
    pdf.set_font("DejaVu", "", 10.5)
    pdf.set_text_color(20, 20, 20)
    pdf.multi_cell(0, 5.6, txt, new_x="LMARGIN", new_y="NEXT")
    pdf.ln(1)


def bullet(txt):
    pdf.set_font("DejaVu", "", 10.5)
    pdf.set_text_color(20, 20, 20)
    x = pdf.get_x()
    pdf.cell(6, 5.6, "•")
    pdf.set_x(x + 6)
    pdf.multi_cell(EPW - 6, 5.6, txt, new_x="LMARGIN", new_y="NEXT")


def imagen(nombre, caption, w=None):
    path = os.path.join(IMG, nombre)
    from PIL import Image
    iw, ih = Image.open(path).size
    if w is None:
        w = min(EPW, 165)
    h = w * ih / iw
    if pdf.get_y() + h + 10 > pdf.h - pdf.b_margin:
        pdf.add_page()
    x = (pdf.w - w) / 2
    pdf.image(path, x=x, w=w)
    pdf.ln(1)
    pdf.set_font("DejaVu", "I", 8.5)
    pdf.set_text_color(*GRIS)
    pdf.multi_cell(0, 4.5, caption, align="C", new_x="LMARGIN", new_y="NEXT")
    pdf.ln(2)


def placeholder(texto, alto=45):
    if pdf.get_y() + alto + 6 > pdf.h - pdf.b_margin:
        pdf.add_page()
    x = pdf.l_margin
    y = pdf.get_y()
    pdf.set_fill_color(245, 246, 248)
    pdf.set_draw_color(150, 160, 175)
    pdf.set_line_width(0.3)
    pdf.set_dash_pattern(dash=1.5, gap=1.5)
    pdf.rect(x, y, EPW, alto, style="DF")
    pdf.set_dash_pattern()
    pdf.set_xy(x, y + alto / 2 - 5)
    pdf.set_font("DejaVu", "B", 10)
    pdf.set_text_color(120, 130, 145)
    pdf.multi_cell(EPW, 5, "[  Insertar captura aqui  ]", align="C", new_x="LMARGIN", new_y="NEXT")
    pdf.set_xy(x, y + alto / 2 + 1)
    pdf.set_font("DejaVu", "I", 8.5)
    pdf.multi_cell(EPW, 4.5, texto, align="C", new_x="LMARGIN", new_y="NEXT")
    pdf.set_y(y + alto + 3)
    pdf.set_text_color(0, 0, 0)


# ==================== CARATULA ====================
pdf.cover = True
pdf.add_page()
pdf.ln(14)
pdf.set_font("DejaVu", "B", 14)
pdf.set_text_color(*AZUL)
pdf.cell(0, 8, UNIVERSIDAD, align="C", new_x="LMARGIN", new_y="NEXT")
pdf.set_font("DejaVu", "", 12)
pdf.set_text_color(0, 0, 0)
pdf.cell(0, 7, "Escuela Profesional de Ciencia de la Computacion", align="C",
         new_x="LMARGIN", new_y="NEXT")
pdf.cell(0, 7, "Ingenieria de Software II", align="C", new_x="LMARGIN", new_y="NEXT")
pdf.ln(18)

# recuadro del titulo
y = pdf.get_y()
pdf.set_fill_color(*AZUL_CLARO)
pdf.set_draw_color(*AZUL)
pdf.set_line_width(0.5)
pdf.rect(pdf.l_margin + 8, y, EPW - 16, 34, style="DF")
pdf.set_xy(pdf.l_margin + 8, y + 7)
pdf.set_font("DejaVu", "B", 20)
pdf.set_text_color(*AZUL)
pdf.cell(EPW - 16, 10, "Laboratorio 07", align="C", new_x="LMARGIN", new_y="NEXT")
pdf.set_x(pdf.l_margin + 8)
pdf.set_font("DejaVu", "B", 14)
pdf.set_text_color(20, 20, 20)
pdf.cell(EPW - 16, 9, "Refactoring y TDD", align="C", new_x="LMARGIN", new_y="NEXT")
pdf.set_y(y + 34)
pdf.ln(16)

pdf.set_font("DejaVu", "", 12)
pdf.set_text_color(0, 0, 0)
pdf.cell(0, 8, "Docente:  D.Sc. Edgar Sarmiento Calisaya", align="C",
         new_x="LMARGIN", new_y="NEXT")
pdf.ln(2)
pdf.cell(0, 8, f"Entregado el {FECHA}", align="C", new_x="LMARGIN", new_y="NEXT")
pdf.ln(10)
pdf.set_font("DejaVu", "B", 13)
pdf.cell(0, 8, NOMBRE, align="C", new_x="LMARGIN", new_y="NEXT")
pdf.set_font("DejaVu", "", 11)
pdf.set_text_color(*GRIS)
pdf.cell(0, 7, f"Semestre {SEMESTRE}", align="C", new_x="LMARGIN", new_y="NEXT")
pdf.cell(0, 7, PERIODO, align="C", new_x="LMARGIN", new_y="NEXT")
pdf.ln(20)

pdf.set_font("DejaVu", "I", 9.5)
pdf.set_text_color(90, 90, 90)
pdf.multi_cell(0, 5,
    '"El alumno declara haber realizado el presente trabajo de acuerdo a las '
    f'normas de la {UNIVERSIDAD}"', align="C")

# ==================== CONTENIDO ====================
pdf.cover = False
pdf.add_page()

h1(1, "Objetivo")
body("Transformar un proyecto con code smells (bugs y vulnerabilidades) en codigo "
     "limpio (Clean Code) y diseno simple, aplicando tecnicas de refactoring, "
     "principios SOLID y el enfoque TDD (Test-Driven Development), reduciendo la "
     "deuda tecnica del sistema.")
h2("Competencia de la practica")
body("Evolucion de software legado mejorando su capacidad de entendimiento, "
     "extension y reutilizacion.")

h1(2, "Entorno y herramientas")
bullet("Lenguaje: Java 21 (paradigma orientado a objetos).")
bullet("Construccion y dependencias: Apache Maven 3.9.")
bullet("Framework de pruebas (xUnit): JUnit 5 (Jupiter).")
bullet("Cobertura de codigo: JaCoCo 0.8.12.")
bullet("Analisis estatico de calidad: SonarQube + SonarLint (ejecutado en el IDE local).")
bullet(f"Control de versiones: Git / GitHub -> {REPO_URL}")

h1(3, "Descripcion del proyecto")
body("Sistema de Gestion de Biblioteca que permite registrar miembros (estudiante, "
     "docente, regular) y materiales (libro, revista, DVD), prestar y devolver "
     "materiales respetando limites por tipo de miembro, calcular multas por retraso "
     "y autenticar a un administrador.")
body("La version inicial (legada) concentraba toda la logica en una unica clase "
     "GestorBiblioteca (God Class) con multiples code smells, bugs y vulnerabilidades "
     "introducidos de forma intencional como punto de partida del refactoring.")

h1(4, "Reporte de issues (SonarQube + revision manual)")
body("Segun la guia, el reporte de issues = issues de SonarQube + issues de revision "
     "manual. A continuacion la captura del analisis de SonarQube (generado en el IDE "
     "local) y la tabla consolidada de los 12 issues identificados.")
placeholder("Captura del dashboard de SonarQube con los issues del proyecto "
            "(code smells, bugs y vulnerabilities).", alto=55)

issues = [
    ("1", "God Class: GestorBiblioteca viola el SRP", "code smell", "Extract Class"),
    ("2", "Primitive Obsession: tipo de miembro como String", "code smell", "Replace Cond. with Polymorphism"),
    ("3", "Primitive Obsession: tipo de material como String", "code smell", "Replace Cond. with Polymorphism"),
    ("4", "Long Method: prestar() hace demasiadas cosas", "code smell", "Extract Method"),
    ("5", "Numeros magicos (limites, dias, tasas)", "code smell", "Extract Constant"),
    ("6", "Codigo duplicado: calculo de multa", "code smell", "Extract Class"),
    ("7", "Credenciales de administrador hardcodeadas", "vulnerability", "Externalizar configuracion"),
    ("8", "Clave de miembro en texto plano", "vulnerability", "Hash SHA-256 + salt"),
    ("9", "Random no seguro para generar IDs", "vulnerability", "SecureRandom"),
    ("10", "Comparacion de String con ==", "bug", "Usar equals()"),
    ("11", "Falta de validacion de entradas (NPE)", "bug", "Validacion + excepciones"),
    ("12", "Acoplamiento fuerte, sin interfaces (viola DIP)", "code smell", "Extract Interface"),
]
pdf.set_font("DejaVu", "", 8.5)
headings = ("#", "Issue", "Categoria", "Tecnica de refactoring")
with pdf.table(width=EPW, col_widths=(6, 46, 22, 36), text_align=("CENTER", "LEFT", "CENTER", "LEFT"),
               headings_style=FontFace(emphasis="BOLD", color=(255, 255, 255), fill_color=AZUL),
               line_height=5) as table:
    row = table.row()
    for hh in headings:
        row.cell(hh)
    for n, t, c, r in issues:
        row = table.row()
        row.cell(n); row.cell(t); row.cell(c); row.cell(r)
pdf.ln(3)

h1(5, "Gestion del trabajo en GitHub (Issues y Project)")
body("Las tareas de la revision se transformaron en GitHub Issues etiquetados (bug, "
     "code smell, vulnerability) y se organizaron en un GitHub Project con el flujo "
     "TO-DO -> IN PROGRESS -> FIX VALIDATION -> DONE. Cada commit de solucion referencia "
     "su issue mediante 'fix #N'.")
placeholder("Captura del tablero de GitHub Project con las columnas y las tarjetas "
            "en estado DONE.", alto=50)
imagen("cap_git_log.png", "Historial de commits: cada refactoring asociado a sus issues con 'fix #N'.")

h1(6, "TDD: pruebas unitarias (Arrange - Act - Assert)")
body("Se disenaron casos de prueba para los componentes a modificar. Siguiendo TDD, "
     "las pruebas se escribieron contra la API limpia objetivo y fallaron al inicio "
     "(estado RED), guiando luego la implementacion del refactoring hasta ponerlas en "
     "verde (GREEN).")
h2("Diseno de casos de prueba (ejemplos)")
pruebas = [
    ("Estudiante presta 4 materiales", "Limite = 3", "El 4to prestamo se rechaza (false)"),
    ("Docente presta 6 materiales", "Limite = 5", "El 6to prestamo se rechaza (false)"),
    ("Devolver con 5 dias de retraso (estudiante)", "tasa 1.0/dia", "Multa = 5.0"),
    ("Prestar material ya prestado", "material ocupado", "Devuelve false"),
    ("Prestar con miembro inexistente", "id invalido", "Lanza IllegalArgumentException"),
]
pdf.set_font("DejaVu", "", 8.5)
with pdf.table(width=EPW, col_widths=(40, 26, 44), text_align="LEFT",
               headings_style=FontFace(emphasis="BOLD", color=(255, 255, 255), fill_color=VERDE),
               line_height=5) as table:
    row = table.row()
    for hh in ("Valores de prueba / Accion", "Condicion", "Resultado esperado"):
        row.cell(hh)
    for a, b, c in pruebas:
        row = table.row()
        row.cell(a); row.cell(b); row.cell(c)
pdf.ln(3)
h2("Estado inicial: RED")
imagen("cap_mvn_red.png", "Las pruebas fallan al inicio (esperado en TDD): faltan las clases de dominio y la validacion.")

h1(7, "Refactorings aplicados (SOLID + tecnicas de Fowler)")

h2("7.1 Replace Conditional with Polymorphism  (issues #2, #3, #5)")
body("Los switch sobre String que decidian limites de prestamo, dias y tasas de multa "
     "se reemplazaron por jerarquias polimorficas: Miembro (Estudiante/Docente/Regular) "
     "y Material (Libro/Revista/Dvd). Los numeros magicos quedaron encapsulados como "
     "constantes en cada subclase.")
imagen("cap_code_before.png", "Antes: switch sobre String con numeros magicos.", w=150)
imagen("cap_code_after.png", "Despues: el comportamiento se resuelve por polimorfismo.", w=150)

h2("7.2 Extract Class: CalculadoraMulta  (issue #6)")
body("La logica de calculo de multa estaba duplicada en devolver() y calcularMulta(). "
     "Se centralizo en la clase CalculadoraMulta, con responsabilidad unica (SRP).")

h2("7.3 Extract Interface: Repositorio + Inyeccion de dependencias  (issue #12)")
body("Se introdujo la interfaz Repositorio<T> con la implementacion RepositorioEnMemoria. "
     "La logica de negocio depende ahora de la abstraccion y no de ArrayList/HashMap "
     "concretos, cumpliendo el Dependency Inversion Principle (DIP).")

h2("7.4 Seguridad: hashing, SecureRandom y autenticacion  (issues #7, #8, #9, #10)")
body("Las contrasenas se almacenan como hash SHA-256 con salt (ClaveSegura), los IDs se "
     "generan con SecureRandom (GeneradorId), las credenciales del admin se inyectan "
     "(ya no estan hardcodeadas) y la comparacion con == se corrigio por equals().")
imagen("cap_sec_before.png", "Antes: credenciales hardcodeadas, Random inseguro y == en Strings.", w=150)
imagen("cap_sec_after.png", "Despues: ServicioAutenticacion con hash seguro y credenciales inyectadas.", w=150)

h2("7.5 Extract Class/Method: ServicioPrestamo + validacion  (issues #1, #4, #11)")
body("La logica de prestamos/devoluciones se extrajo de la God Class a ServicioPrestamo "
     "(SRP), dividiendo el metodo largo en metodos pequenos y con nombre (Extract Method) "
     "y agregando validacion de entradas que lanza IllegalArgumentException en lugar de "
     "NullPointerException. GestorBiblioteca quedo como una fachada delgada que delega en "
     "los servicios especializados.")

h1(8, "Resultados de la ejecucion de pruebas (GREEN)")
body("Tras el refactoring, las 31 pruebas unitarias pasan correctamente, confirmando que "
     "el comportamiento externo del sistema se preservo (refactoring exitoso).")
imagen("cap_mvn_test.png", "Ejecucion de 'mvn test': 31 pruebas, 0 fallos, BUILD SUCCESS.")

h1(9, "Cobertura de codigo")
body("El reporte de JaCoCo muestra una cobertura de instrucciones del 92.7%. Los servicios "
     "y entidades de negocio (logica refactorizada) alcanzan cerca del 100%.")
imagen("cap_coverage.png", "Cobertura de instrucciones por componente (JaCoCo).", w=150)

h1(10, "Conclusiones")
bullet("Se eliminaron los 12 issues identificados aplicando Clean Code, SOLID y tecnicas "
       "de refactoring de Fowler.")
bullet("El enfoque TDD (RED -> GREEN) garantizo que el comportamiento externo se mantuviera "
       "intacto: las 31 pruebas pasan y la cobertura supera el 90%.")
bullet("La God Class se descompuso en servicios con responsabilidad unica, reduciendo el "
       "acoplamiento y la deuda tecnica, y mejorando la extensibilidad del sistema.")
bullet("Las vulnerabilidades (credenciales hardcodeadas, claves en texto plano, Random "
       "inseguro) fueron corregidas siguiendo buenas practicas de seguridad.")

pdf.output(OUT)
print("PDF generado:", OUT)
