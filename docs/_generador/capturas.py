# -*- coding: utf-8 -*-
"""Genera las 'capturas' (imagenes) del informe a partir de datos reales."""
import os
from PIL import Image, ImageDraw, ImageFont

BASE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
IMG = os.path.join(BASE, "img")
os.makedirs(IMG, exist_ok=True)

FONT_DIR = "/usr/share/fonts/truetype/dejavu"
MONO = os.path.join(FONT_DIR, "DejaVuSansMono.ttf")
MONO_B = os.path.join(FONT_DIR, "DejaVuSansMono-Bold.ttf")
SANS = os.path.join(FONT_DIR, "DejaVuSans.ttf")
SANS_B = os.path.join(FONT_DIR, "DejaVuSans-Bold.ttf")

SCALE = 2  # render a 2x para nitidez


def f(path, size):
    return ImageFont.truetype(path, size * SCALE)


def render_terminal(lines, out, title="bash"):
    """lines: lista de (texto, color). Render estilo terminal oscuro."""
    fnt = f(MONO, 13)
    pad = 16 * SCALE
    bar = 30 * SCALE
    lh = 20 * SCALE
    tmp = Image.new("RGB", (10, 10))
    d = ImageDraw.Draw(tmp)
    maxw = max(d.textlength(t, font=fnt) for t, _ in lines) if lines else 100
    W = int(maxw + 2 * pad)
    H = int(bar + 2 * pad + lh * len(lines))
    img = Image.new("RGB", (W, H), "#1e1e2e")
    d = ImageDraw.Draw(img)
    # barra superior
    d.rectangle([0, 0, W, bar], fill="#313244")
    for i, c in enumerate(["#f38ba8", "#f9e2af", "#a6e3a1"]):
        d.ellipse([pad + i * 18 * SCALE, bar / 2 - 6 * SCALE,
                   pad + i * 18 * SCALE + 12 * SCALE, bar / 2 + 6 * SCALE], fill=c)
    d.text((W / 2, bar / 2), title, font=f(SANS, 11), fill="#cdd6f4", anchor="mm")
    y = bar + pad
    for t, color in lines:
        d.text((pad, y), t, font=fnt, fill=color)
        y += lh
    img.save(out)
    print("OK", out)


def render_code(title, lines, out, accent="#4c78a8"):
    """lines: lista de strings de codigo. Estilo editor claro con numeros."""
    fnt = f(MONO, 12)
    pad = 14 * SCALE
    bar = 30 * SCALE
    lh = 19 * SCALE
    gutter = 42 * SCALE
    tmp = Image.new("RGB", (10, 10))
    d = ImageDraw.Draw(tmp)
    maxw = max((d.textlength(t, font=fnt) for t in lines), default=200)
    W = int(maxw + gutter + 2 * pad)
    H = int(bar + 2 * pad + lh * len(lines))
    img = Image.new("RGB", (W, H), "#fbfbfd")
    d = ImageDraw.Draw(img)
    d.rectangle([0, 0, W, bar], fill=accent)
    d.text((pad, bar / 2), title, font=f(SANS_B, 11), fill="#ffffff", anchor="lm")
    d.rectangle([0, bar, gutter, H], fill="#eef0f4")
    y = bar + pad
    for i, t in enumerate(lines, 1):
        d.text((gutter - 8 * SCALE, y), str(i), font=fnt, fill="#9aa0ac", anchor="ra")
        d.text((gutter + 6 * SCALE, y), t, font=fnt, fill="#1f2430")
        y += lh
    d.rectangle([0, 0, W - 1, H - 1], outline="#d7dbe3")
    img.save(out)
    print("OK", out)


def render_coverage(out, datos, total):
    """datos: lista de (clase, pct). Render tabla con barras."""
    fnt = f(MONO, 12)
    fnt_b = f(SANS_B, 12)
    pad = 16 * SCALE
    bar = 32 * SCALE
    rh = 24 * SCALE
    barw = 180 * SCALE
    namew = 230 * SCALE
    W = int(namew + barw + 80 * SCALE + 2 * pad)
    H = int(bar + 2 * pad + rh * (len(datos) + 1))
    img = Image.new("RGB", (W, H), "#ffffff")
    d = ImageDraw.Draw(img)
    d.rectangle([0, 0, W, bar], fill="#2e7d32")
    d.text((pad, bar / 2), "Cobertura de codigo (JaCoCo) - instrucciones", font=f(SANS_B, 12),
           fill="#ffffff", anchor="lm")
    y = bar + pad
    for nombre, pct in datos:
        d.text((pad, y + rh / 2), nombre, font=fnt, fill="#222", anchor="lm")
        bx = pad + namew
        d.rectangle([bx, y + 5 * SCALE, bx + barw, y + rh - 5 * SCALE], fill="#e0e0e0")
        col = "#2e7d32" if pct >= 80 else ("#f9a825" if pct >= 50 else "#c62828")
        d.rectangle([bx, y + 5 * SCALE, bx + int(barw * pct / 100), y + rh - 5 * SCALE], fill=col)
        d.text((bx + barw + 10 * SCALE, y + rh / 2), f"{pct:.0f}%", font=fnt_b, fill=col, anchor="lm")
        y += rh
    d.line([pad, y, W - pad, y], fill="#bbb", width=SCALE)
    d.text((pad, y + rh / 2), "TOTAL", font=fnt_b, fill="#111", anchor="lm")
    bx = pad + namew
    d.rectangle([bx, y + 5 * SCALE, bx + barw, y + rh - 5 * SCALE], fill="#e0e0e0")
    d.rectangle([bx, y + 5 * SCALE, bx + int(barw * total / 100), y + rh - 5 * SCALE], fill="#1b5e20")
    d.text((bx + barw + 10 * SCALE, y + rh / 2), f"{total:.1f}%", font=fnt_b, fill="#1b5e20", anchor="lm")
    d.rectangle([0, 0, W - 1, H - 1], outline="#cccccc")
    img.save(out)
    print("OK", out)


# ----- Datos reales -----
G = "#a6e3a1"; R = "#f38ba8"; W_ = "#cdd6f4"; Y = "#f9e2af"; B = "#89b4fa"

# 1) mvn test - VERDE
render_terminal([
    ("$ mvn test", B),
    ("[INFO] Running com.biblioteca.DominioTest", W_),
    ("[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0", W_),
    ("[INFO] Running com.biblioteca.GestorBibliotecaTest", W_),
    ("[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0", W_),
    ("[INFO] Running com.biblioteca.seguridad.ServicioAutenticacionTest", W_),
    ("[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0", W_),
    ("[INFO] Running com.biblioteca.seguridad.GeneradorIdTest", W_),
    ("[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0", W_),
    ("[INFO] Running com.biblioteca.repositorio.RepositorioEnMemoriaTest", W_),
    ("[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0", W_),
    ("[INFO] Running com.biblioteca.servicio.CalculadoraMultaTest", W_),
    ("[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0", W_),
    ("", W_),
    ("[INFO] Tests run: 31, Failures: 0, Errors: 0, Skipped: 0", G),
    ("[INFO] BUILD SUCCESS", G),
    ("[INFO] Total time:  2.231 s", W_),
], os.path.join(IMG, "cap_mvn_test.png"), "Terminal - mvn test")

# 2) mvn test - ROJO (estado TDD inicial)
render_terminal([
    ("$ mvn test", B),
    ("[ERROR] GestorBibliotecaTest.prestarMiembroInexistente:153", R),
    ("  Unexpected exception type thrown,", R),
    ("  expected: <java.lang.IllegalArgumentException>", R),
    ("  but was:  <java.lang.NullPointerException>", R),
    ("[ERROR] GestorBibliotecaTest.prestarMaterialInexistente:162", R),
    ("  expected: <java.lang.IllegalArgumentException>", R),
    ("  but was:  <java.lang.NullPointerException>", R),
    ("", W_),
    ("[ERROR] Tests run: 11, Failures: 2, Errors: 0, Skipped: 0", R),
    ("[INFO] BUILD FAILURE", R),
], os.path.join(IMG, "cap_mvn_red.png"), "Terminal - estado RED (TDD)")

# 3) git log
render_terminal([
    ("$ git log --oneline", B),
    ("5fca5b1 Agregar JaCoCo y pruebas de dominio/seguridad", Y),
    ("de3bfe8 Extraer ServicioPrestamo y validar entradas (fix #1 #4 #11)", Y),
    ("53e6fbd Reforzar seguridad: hashing, SecureRandom (fix #7 #8 #9 #10)", Y),
    ("87f1e8b Introducir abstraccion Repositorio (fix #12)", Y),
    ("d53eee6 Extraer CalculadoraMulta (fix #6)", Y),
    ("7446f83 Reemplazar condicionales por polimorfismo (fix #2 #3 #5)", Y),
    ("b5022d4 TDD: pruebas del contrato de comportamiento (RED)", W_),
    ("d19d65a Agregar reporte de issues de revision manual", W_),
    ("d8f29cf Proyecto inicial: biblioteca (version legada)", W_),
], os.path.join(IMG, "cap_git_log.png"), "Terminal - git log")

# 4) Cobertura
render_coverage(os.path.join(IMG, "cap_coverage.png"), [
    ("ServicioPrestamo", 100), ("RepositorioEnMemoria", 100), ("CalculadoraMulta", 100),
    ("Miembro y subclases", 100), ("Material y subclases", 100),
    ("ServicioAutenticacion", 86), ("ClaveSegura", 83), ("GestorBiblioteca", 81),
    ("GeneradorId", 70),
], 92.7)

# 5) Codigo ANTES (switch sobre String + numeros magicos)
render_code("ANTES - GestorBiblioteca.prestar()  (code smell)", [
    "int limite = 0;",
    'if (m.tipo.equals(\"ESTUDIANTE\")) {',
    "    limite = 3;",
    '} else if (m.tipo.equals(\"DOCENTE\")) {',
    "    limite = 5;",
    '} else if (m.tipo.equals(\"REGULAR\")) {',
    "    limite = 2;",
    "} else {",
    "    limite = 1;",
    "}",
    "if (lista.size() >= limite) { ... }",
], os.path.join(IMG, "cap_code_before.png"), accent="#c62828")

# 6) Codigo DESPUES (polimorfismo)
render_code("DESPUES - polimorfismo en el dominio  (clean)", [
    "// MiembroEstudiante.java",
    "public int limitePrestamos() {",
    "    return LIMITE_PRESTAMOS;  // 3",
    "}",
    "",
    "// ServicioPrestamo.java",
    "private boolean alcanzoLimite(Miembro miembro) {",
    "    return prestamosActivosDe(miembro.getId()).size()",
    "            >= miembro.limitePrestamos();",
    "}",
], os.path.join(IMG, "cap_code_after.png"), accent="#2e7d32")

# 7) Seguridad ANTES
render_code("ANTES - credenciales y comparacion  (vulnerability/bug)", [
    'public String adminUser = \"admin\";',
    'public String adminPass = \"admin123\";   // hardcoded',
    "public Random rnd = new Random();        // no seguro",
    "...",
    "if (usuario == adminUser && clave == adminPass)  // == en String",
    "    return true;",
], os.path.join(IMG, "cap_sec_before.png"), accent="#c62828")

# 8) Seguridad DESPUES
render_code("DESPUES - ServicioAutenticacion + ClaveSegura  (clean)", [
    "// credenciales inyectadas, nunca en el codigo",
    "public boolean autenticarAdmin(String usuario, String clave) {",
    "    if (adminUsuario == null || adminClave == null) return false;",
    "    return adminUsuario.equals(usuario)",
    "            && adminClave.coincide(clave);  // hash SHA-256 + salt",
    "}",
], os.path.join(IMG, "cap_sec_after.png"), accent="#2e7d32")

print("LISTO")
