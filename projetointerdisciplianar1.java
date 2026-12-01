import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class KoraInterfacePrototipo extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JLabel lblIdiomaAtual;
    private boolean modulo1Concluido = false;
    private JButton btnModulo2;
    private JLabel lblStatusMod2;

    // Paleta de Cores (Baseada nos Wireframes KORA)
    private final Color COR_PRIMARIA = new Color(30, 58, 138);    // Azul Marinho Acadêmico
    private final Color COR_SECUNDARIA = new Color(59, 130, 246); // Azul Claro
    private final Color COR_FUNDO = new Color(248, 250, 252);     // Cinza Muito Claro
    private final Color COR_CULTURA = new Color(254, 243, 199);   // Amarelo Suave (Notas Culturais)
    private final Color COR_BORDA_CULTURA = new Color(245, 158, 11);

    public KoraInterfacePrototipo() {
        setTitle("KORA - Plataforma Digital para Apoio ao Estudo de Línguas Estrangeiras");
        setSize(950, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. Cabeçalho Fixo
        add(criarCabecalho(), BorderLayout.NORTH);

        // 2. Painel Central com Navegação entre Telas (CardLayout)
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(criarTela1SelecaoIdioma(), "TELA_INICIO");
        mainPanel.add(criarTela2TrilhaLogica(), "TELA_TRILHA");
        mainPanel.add(criarTela3AmbienteEstudo(), "TELA_ESTUDO");

        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel criarCabecalho() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COR_PRIMARIA);
        header.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel logo = new JLabel("KORA | Estudo Autônomo Sem Infoxicação");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("SansSerif", Font.BOLD, 18));

        JPanel navButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        navButtons.setOpaque(false);

        JButton btnInicio = criarBotaoNav("1. Idiomas");
        JButton btnTrilha = criarBotaoNav("2. Trilha Lógica (B1/B2)");
        JButton btnEstudo = criarBotaoNav("3. Estudo & Cultura");

        btnInicio.addActionListener(e -> cardLayout.show(mainPanel, "TELA_INICIO"));
        btnTrilha.addActionListener(e -> cardLayout.show(mainPanel, "TELA_TRILHA"));
        btnEstudo.addActionListener(e -> cardLayout.show(mainPanel, "TELA_ESTUDO"));

        navButtons.add(btnInicio);
        navButtons.add(btnTrilha);
        navButtons.add(btnEstudo);

        header.add(logo, BorderLayout.WEST);
        header.add(navButtons, BorderLayout.EAST);
        return header;
    }

    private JButton criarBotaoNav(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(Color.WHITE);
        btn.setForeground(COR_PRIMARIA);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        return btn;
    }

    // =========================================================================
    // TELA 1: SELEÇÃO DE IDIOMA (Inclui Línguas de Menor Difusão)
    // =========================================================================
    private JPanel criarTela1SelecaoIdioma() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(COR_FUNDO);
        panel.setBorder(new EmptyBorder(30, 40, 30, 40));

        JPanel topo = new JPanel(new GridLayout(2, 1, 5, 5));
        topo.setOpaque(false);
        JLabel titulo = new JLabel("Organize seu aprendizado de idiomas sem infoxicação", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(COR_PRIMARIA);

        JLabel subtitulo = new JLabel("Selecione um idioma para acessar trilhas curadas (Níveis Intermediário B1 e Avançado B2)", SwingConstants.CENTER);
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitulo.setForeground(Color.DARK_GRAY);

        topo.add(titulo);
        topo.add(subtitulo);
        panel.add(topo, BorderLayout.NORTH);

        // Cards de Idiomas
        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 20, 20));
        cardsPanel.setOpaque(false);

        cardsPanel.add(criarCardIdioma("Inglês (B1/B2)", "Trilha Intermediária • Curadoria REA & Podcasts Autênticos", "Inglês"));
        cardsPanel.add(criarCardIdioma("Espanhol (B1/B2)", "Trilha Intermediária • Expressões Regionais & Leituras", "Espanhol"));
        cardsPanel.add(criarCardIdioma("Coreano (B1)", "Idioma de Menor Difusão • Repositório Aberto & Cultura", "Coreano"));

        panel.add(cardsPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel criarCardIdioma(String titulo, String descricao, String idiomaNome) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(203, 213, 225), 1, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblTit = new JLabel(titulo);
        lblTit.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTit.setForeground(COR_PRIMARIA);

        JTextArea txtDesc = new JTextArea(descricao);
        txtDesc.setWrapStyleWord(true);
        txtDesc.setLineWrap(true);
        txtDesc.setEditable(false);
        txtDesc.setOpaque(false);
        txtDesc.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JButton btnIniciar = new JButton("Acessar Trilha Lógica");
        btnIniciar.setBackground(COR_SECUNDARIA);
        btnIniciar.setForeground(Color.WHITE);
        btnIniciar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnIniciar.addActionListener(e -> {
            lblIdiomaAtual.setText("Trilha Selecionada: " + idiomaNome + " — Nível B1 (Intermediário)");
            cardLayout.show(mainPanel, "TELA_TRILHA");
        });

        card.add(lblTit, BorderLayout.NORTH);
        card.add(txtDesc, BorderLayout.CENTER);
        card.add(btnIniciar, BorderLayout.SOUTH);
        return card;
    }

    // =========================================================================
    // TELA 2: TRILHA LÓGICA SEQUENCIAL (Bloqueio e Liberação Progressiva)
    // =========================================================================
    private JPanel criarTela2TrilhaLogica() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(COR_FUNDO);
        panel.setBorder(new EmptyBorder(25, 40, 25, 40));

        lblIdiomaAtual = new JLabel("Trilha Selecionada: Inglês — Nível B1 (Intermediário)");
        lblIdiomaAtual.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblIdiomaAtual.setForeground(COR_PRIMARIA);
        panel.add(lblIdiomaAtual, BorderLayout.NORTH);

        JPanel listaModulos = new JPanel(new GridLayout(3, 1, 15, 15));
        listaModulos.setOpaque(false);

        // Módulo 1 (Desbloqueado)
        JPanel mod1 = new JPanel(new BorderLayout(10, 10));
        mod1.setBackground(Color.WHITE);
        mod1.setBorder(BorderFactory.createCompoundBorder(new LineBorder(COR_SECUNDARIA, 2), new EmptyBorder(15, 15, 15, 15)));
        JLabel lblMod1 = new JLabel("Módulo 1: Superando o Platô Básico — Diálogos Naturais (Disponível)");
        lblMod1.setFont(new Font("SansSerif", Font.BOLD, 15));
        JButton btnAbrirMod1 = new JButton("Estudar Lição 1");
        btnAbrirMod1.setBackground(COR_PRIMARIA);
        btnAbrirMod1.setForeground(Color.WHITE);
        btnAbrirMod1.addActionListener(e -> cardLayout.show(mainPanel, "TELA_ESTUDO"));
        mod1.add(lblMod1, BorderLayout.WEST);
        mod1.add(btnAbrirMod1, BorderLayout.EAST);

        // Módulo 2 (Bloqueado até concluir o 1)
        JPanel mod2 = new JPanel(new BorderLayout(10, 10));
        mod2.setBackground(new Color(241, 245, 249));
        mod2.setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.LIGHT_GRAY, 1), new EmptyBorder(15, 15, 15, 15)));
        lblStatusMod2 = new JLabel("Módulo 2: Expressões Idiomáticas e Humor Local [BLOQUEADO - Conclua o Módulo 1]");
        lblStatusMod2.setFont(new Font("SansSerif", Font.ITALIC, 14));
        lblStatusMod2.setForeground(Color.GRAY);
        btnModulo2 = new JButton("Bloqueado");
        btnModulo2.setEnabled(false);
        btnModulo2.addActionListener(e -> cardLayout.show(mainPanel, "TELA_ESTUDO"));
        mod2.add(lblStatusMod2, BorderLayout.WEST);
        mod2.add(btnModulo2, BorderLayout.EAST);

        // Módulo 3 (Bloqueado)
        JPanel mod3 = new JPanel(new BorderLayout(10, 10));
        mod3.setBackground(new Color(241, 245, 249));
        mod3.setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.LIGHT_GRAY, 1), new EmptyBorder(15, 15, 15, 15)));
        JLabel lblMod3 = new JLabel("Módulo 3: Compreensão Auditiva Avançada — Podcasts Nativos [BLOQUEADO]");
        lblMod3.setFont(new Font("SansSerif", Font.ITALIC, 14));
        lblMod3.setForeground(Color.GRAY);
        mod3.add(lblMod3, BorderLayout.WEST);

        listaModulos.add(mod1);
        listaModulos.add(mod2);
        listaModulos.add(mod3);

        panel.add(listaModulos, BorderLayout.CENTER);
        return panel;
    }

    // =========================================================================
    // TELA 3: AMBIENTE DE ESTUDO, CURADORIA REA & IMERSÃO SOCIOCULTURAL
    // =========================================================================
    private JPanel criarTela3AmbienteEstudo() {
        JPanel panel = new JPanel(new BorderLayout(20, 15));
        panel.setBackground(COR_FUNDO);
        panel.setBorder(new EmptyBorder(20, 30, 20, 30));

        // Topo: Metadados de Curadoria e Licença
        JPanel headerCuradoria = new JPanel(new BorderLayout());
        headerCuradoria.setBackground(Color.WHITE);
headerCuradoria.setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.LIGHT_GRAY), new EmptyBorder(10, 15, 10, 15)));
JLabel lblFonte = new JLabel("Material Curado: Áudio Autêntico + Transcrição | Licença: Creative Commons (CC BY-SA 4.0) - Wikimedia");
lblFonte.setFont(new Font("SansSerif", Font.BOLD, 12));
lblFonte.setForeground(new Color(22, 101, 52)); // Verde
JButton btnLinkOficial = new JButton("Abrir Fonte Oficial");
btnLinkOficial.addActionListener(e -> JOptionPane.showMessageDialog(this,
"Redirecionando para a página oficial do autor original conforme diretriz de direitos autorais do projeto KORA.",
"Curadoria KORA", JOptionPane.INFORMATION_MESSAGE));
headerCuradoria.add(lblFonte, BorderLayout.WEST);
headerCuradoria.add(btnLinkOficial, BorderLayout.EAST);
panel.add(headerCuradoria, BorderLayout.NORTH);
// Centro Dividido: Conteúdo Principal (Esquerda) + Notas Socioculturais (Direita)
JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
splitPane.setDividerLocation(530);
splitPane.setResizeWeight(0.6);
// Painel Esquerdo: Player Simulado e Texto
JPanel painelTexto = new JPanel(new BorderLayout(10, 10));
painelTexto.setBackground(Color.WHITE);
painelTexto.setBorder(new EmptyBorder(15, 15, 15, 15));
JButton btnPlayer = new JButton("▶ Reproduzir Áudio Nativo (Velocidade Natural - 02:15)");
btnPlayer.setBackground(COR_SECUNDARIA);
btnPlayer.setForeground(Color.WHITE);
btnPlayer.addActionListener(e -> JOptionPane.showMessageDialog(this, "Reproduzindo insumo compreensível (i+1) para nível intermediário..."));
JTextArea textoLicao = new JTextArea(
"Diálogo Contextualizado (Linguagem Real do Dia a Dia):\n\n" +
"— 'Hey, are we still on for tonight?'\n" +
"— 'Actually, I'm feeling a bit under the weather, so I might have to take a rain check.'\n" +
"— 'No worries at all! Get some rest and we'll catch up next week.'\n\n" +
"Nota Pedagógica:\n" +
"Diferente dos livros tradicionais engessados, nativos utilizam reduções e expressões idiomáticas para recusar convites de forma educada."
);
textoLicao.setWrapStyleWord(true);
textoLicao.setLineWrap(true);
textoLicao.setEditable(false);
textoLicao.setFont(new Font("SansSerif", Font.PLAIN, 14));
painelTexto.add(btnPlayer, BorderLayout.NORTH);
painelTexto.add(new JScrollPane(textoLicao), BorderLayout.CENTER);
// Painel Direito: Imersão Sociocultural (Diferencial do Projeto)
JPanel painelCultura = new JPanel(new BorderLayout(10, 10));
painelCultura.setBackground(COR_CULTURA);
painelCultura.setBorder(BorderFactory.createCompoundBorder(
new LineBorder(COR_BORDA_CULTURA, 2),
new EmptyBorder(15, 15, 15, 15)
));
JLabel lblCulturaTit = new JLabel("Imersão Sociocultural & Pragmática");
lblCulturaTit.setFont(new Font("SansSerif", Font.BOLD, 15));
lblCulturaTit.setForeground(new Color(146, 64, 14));
JTextArea txtCultura = new JTextArea(
"1. 'Under the weather'\n" +
"Significado: Sentir-se levemente indisposto ou doente.\n" +
"Contexto: Muito comum em ambientes informais e de trabalho.\n\n" +
"2. 'Take a rain check'\n" +
"Origem Cultural: Surgiu nos jogos de beisebol nos EUA, onde espectadores recebiam um bilhete para voltar outro dia caso chovesse.\n" +
"Uso Atual: Forma educada de adiar um convite mostrando interesse real em remarcar."
);
txtCultura.setWrapStyleWord(true);
txtCultura.setLineWrap(true);
txtCultura.setEditable(false);
txtCultura.setOpaque(false);
txtCultura.setFont(new Font("SansSerif", Font.PLAIN, 13));
painelCultura.add(lblCulturaTit, BorderLayout.NORTH);
painelCultura.add(txtCultura, BorderLayout.CENTER);
splitPane.setLeftComponent(painelTexto);
splitPane.setRightComponent(painelCultura);
panel.add(splitPane, BorderLayout.CENTER);
// Rodapé: Concluir Lição e Desbloquear Próximo Módulo
JButton btnConcluir = new JButton("Concluir Módulo 1 e Desbloquear Próxima Etapa ✓");
btnConcluir.setBackground(new Color(22, 163, 74));
btnConcluir.setForeground(Color.WHITE);
btnConcluir.setFont(new Font("SansSerif", Font.BOLD, 14));
btnConcluir.addActionListener(e -> {
modulo1Concluido = true;
btnModulo2.setEnabled(true);
btnModulo2.setText("Estudar Lição 2");
btnModulo2.setBackground(COR_PRIMARIA);
btnModulo2.setForeground(Color.WHITE);
lblStatusMod2.setText("Módulo 2: Expressões Idiomáticas e Humor Local (Desbloqueado!)");
lblStatusMod2.setForeground(COR_PRIMARIA);
lblStatusMod2.setFont(new Font("SansSerif", Font.BOLD, 14));
JOptionPane.showMessageDialog(this, "Parabéns! Módulo 1 concluído. O Módulo 2 foi desbloqueado na sua trilha sequencial.");
cardLayout.show(mainPanel, "TELA_TRILHA");
});
panel.add(btnConcluir, BorderLayout.SOUTH);
return panel;
}
public static void main(String[] args) {
SwingUtilities.invokeLater(() -> {
new KoraInterfacePrototipo().setVisible(true);
});
}
}
