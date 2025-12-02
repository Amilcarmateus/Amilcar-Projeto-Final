import com.sun.jna.Library;
import com.sun.jna.Native;
import java.util.Scanner;
import javax.swing.JFileChooser;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;


public class Main {

    // Interface que representa a DLL, usando JNA
    public interface ImpressoraDLL extends Library {
        ImpressoraDLL INSTANCE = (ImpressoraDLL) Native.load(
                "C:\\Users\\richard.spanhol\\Downloads\\Java-Aluno EM\\Java-Aluno EM\\E1_Impressora01.dll",
                ImpressoraDLL.class
        );

        int AbreConexaoImpressora(int tipo, String modelo, String conexao, int param);
        int FechaConexaoImpressora();
        int ImpressaoTexto(String dados, int posicao, int estilo, int tamanho);
        int Corte(int avanco);
        int ImpressaoQRCode(String dados, int tamanho, int nivelCorrecao);
        int ImpressaoCodigoBarras(int tipo, String dados, int altura, int largura, int HRI);
        int AvancaPapel(int linhas);
        int StatusImpressora(int param);
        int AbreGavetaElgin();
        int AbreGaveta(int pino, int ti, int tf);
        int SinalSonoro(int qtd, int tempoInicio, int tempoFim);
        int ModoPagina();
        int LimpaBufferModoPagina();
        int ImprimeModoPagina();
        int ModoPadrao();
        int PosicaoImpressaoHorizontal(int posicao);
        int PosicaoImpressaoVertical(int posicao);
        int ImprimeXMLSAT(String dados, int param);
        int ImprimeXMLCancelamentoSAT(String dados, String assQRCode, int param);
    }

    private static boolean conexaoAberta = false;
    private static int tipo;
    private static String modelo;
    private static String conexao;
    private static int parametro;

    private static final Scanner scanner = new Scanner(System.in);

    // Função para ler arquivo como string UTF-8
    private static String lerArquivoComoString(String path) throws IOException {
        FileInputStream fis = new FileInputStream(path);
        byte[] data = fis.readAllBytes();
        fis.close();
        return new String(data, StandardCharsets.UTF_8);
    }

    // Função para capturar entrada do usuário
    private static String capturarEntrada(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    // Função para configurar conexão
    public static void configurarConexao() {
        System.out.println("\nConfigurar Conexão da Impressora");
        while (true) {
            try {
                tipo = Integer.parseInt(capturarEntrada("Digite o tipo da impressora (ex: 0): "));
                break;
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Tente novamente.");
            }
        }
        modelo = capturarEntrada("Digite o modelo da impressora (ex: ELGIN): ");
        conexao = capturarEntrada("Digite a conexão (ex: USB, COM1, etc): ");
        while (true) {
            try {
                parametro = Integer.parseInt(capturarEntrada("Digite o parâmetro (ex: 0): "));
                break;
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Tente novamente.");
            }
        }
        System.out.println("Configuração salva com sucesso!");
    }

    // Função para abrir conexão
    public static void abrirConexao() {
        if (conexaoAberta) {
            System.out.println("Conexão já está aberta!");
            return;
        }
        int resultado = ImpressoraDLL.INSTANCE.AbreConexaoImpressora(tipo, modelo, conexao, parametro);
        if (resultado == 0) {
            conexaoAberta = true;
            System.out.println("Conexão aberta com sucesso!");
        } else {
            System.out.println("Falha ao abrir conexão. Código erro: " + resultado);
        }
    }

    // Função para fechar conexão
    public static void fecharConexao() {
        if (!conexaoAberta) {
            System.out.println("Nenhuma conexão aberta.");
            return;
        }
        int resultado = ImpressoraDLL.INSTANCE.FechaConexaoImpressora();
        if (resultado == 0) {
            conexaoAberta = false;
            System.out.println("Conexão fechada com sucesso!");
        } else {
            System.out.println("Falha ao fechar conexão. Código erro: " + resultado);
        }
    }

    // Função para imprimir texto
    public static void imprimirTexto() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão antes de imprimir.");
            return;
        } else {

            int result = ImpressoraDLL.INSTANCE.ImpressaoTexto("Teste de impressao",1,4,0);
            if (result == 0) {
                System.out.println("Código de barras impresso com sucesso!");
            } else {
                System.out.println("Erro ao imprimir código de barras. Código: " + result);
            }
        }
    }

    // Função para imprimir QR Code
    public static void imprimirQRCode() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão antes de imprimir.");
            return;
        } else {

            int result = ImpressoraDLL.INSTANCE.ImpressaoQRCode("TESTE", 6, 4);
            if (result == 0) {
                System.out.println("Código de barras impresso com sucesso!");
            } else {
                System.out.println("Erro ao imprimir código de barras. Código: " + result);
            }
        }
    }

    // Função para imprimir Código de Barras
    public static void imprimirCodigoBarras() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão antes de imprimir.");
            return;
        } else {

            int result = ImpressoraDLL.INSTANCE.ImpressaoCodigoBarras(8, "{A012345678912", 100, 2, 3);
            if (result == 0) {
                System.out.println("Código de barras impresso com sucesso!");
            } else {
                System.out.println("Erro ao imprimir código de barras. Código: " + result);
            }
        }
    }

    // Função para avançar papel
    public static void avancarPapel() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão antes de imprimir.");
            return;
        } else {

            int result = ImpressoraDLL.INSTANCE.AvancaPapel(2);
            if (result == 0) {
                System.out.println("Código de barras impresso com sucesso!");
            } else {
                System.out.println("Erro ao imprimir código de barras. Código: " + result);
            }
        }
    }

    // Função para cortar papel
    public static void realizarCorte() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão antes de imprimir.");
            return;
        } else {

            int result = ImpressoraDLL.INSTANCE.Corte(2);
            if (result == 0) {
                System.out.println("Código de barras impresso com sucesso!");
            } else {
                System.out.println("Erro ao imprimir código de barras. Código: " + result);
            }
        }
    }


    // Função para emitir sinal sonoro
    public static void emitirSinalSonoro() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão antes de imprimir.");
            return;
        } else {

            int result = ImpressoraDLL.INSTANCE.SinalSonoro(4,5,5);
            if (result == 0) {
                System.out.println("Código de barras impresso com sucesso!");
            } else {
                System.out.println("Erro ao imprimir código de barras. Código: " + result);
            }
        }
    }

    // Função para abrir gaveta Elgin
    public static void abrirGavetaElgin() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão antes de imprimir.");
            return;
        } else {

            int result = ImpressoraDLL.INSTANCE.AbreGavetaElgin();
            if (result == 0) {
                System.out.println("Código de barras impresso com sucesso!");
            } else {
                System.out.println("Erro ao imprimir código de barras. Código: " + result);
            }
        }
    }

    // Função para abrir gaveta genérica
    public static void abrirGaveta() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão antes de imprimir.");
            return;
        } else {

            int result = ImpressoraDLL.INSTANCE.AbreGaveta(1,5,10);
            if (result == 0) {
                System.out.println("Código de barras impresso com sucesso!");
            } else {
                System.out.println("Erro ao imprimir código de barras. Código: " + result);
            }
        }
    }


    // Função para imprimir XML SAT
    public static void imprimirXMLSAT() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão antes de imprimir.");
            return;
        } else {

            int result = ImpressoraDLL.INSTANCE.ImprimeXMLSAT("C:\\Users\\kwame_amilcar\\Downloads\\Java-Aluno Graduacao\\Java-Aluno Graduacao\\XMLSAT.xml", 0);
            if (result == 0) {
                System.out.println("Código de barras impresso com sucesso!");
            } else {
                System.out.println("Erro ao imprimir código de barras. Código: " + result);
            }
        }
    }

    // Função para imprimir XML Cancelamento SAT
    public static void imprimirXMLCancelamentoSAT() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão antes de imprimir.");
            return;
        } else {

            String assQRcode= ("Q5DLkpdRijIRGY6YSSNsTWK1TztHL1vD0V1Jc4spo/CEUqICEb9SFy82ym8EhBRZjbh3btsZhF+sjHqEMR159i4agru9x6KsepK/q0E2e5xlU5cv3m1woYfgHyOkWDNcSdMsS6bBh2Bpq6s89yJ9Q6qh/J8YHi306ce9Tqb/drKvN2XdE5noRSS32TAWuaQEVd7u+TrvXlOQsE3fHR1D5f1saUwQLPSdIv01NF6Ny7jZwjCwv1uNDgGZONJdlTJ6p0ccqnZvuE70aHOI09elpjEO6Cd+orI7XHHrFCwhFhAcbalc+ZfO5b/+vkyAHS6CYVFCDtYR9Hi5qgdk31v23w==");
            int result = ImpressoraDLL.INSTANCE.ImprimeXMLCancelamentoSAT("C:\\Users\\kwame_amilcar\\Downloads\\Java-Aluno Graduacao\\Java-Aluno Graduacao\\CANC_SAT.xml", assQRcode, 0);
            if (result == 0) {
                System.out.println("Código de barras impresso com sucesso!");
            } else {
                System.out.println("Erro ao imprimir código de barras. Código: " + result);
            }
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n*****************");
            System.out.println("****** MENU IMPRESSORA ******");
            System.out.println("*****************\n");

            System.out.println("1  - Configurar Conexão");
            System.out.println("2  - Abrir Conexão");
            System.out.println("3  - Impressão Texto");
            System.out.println("4  - Impressão QRCode");
            System.out.println("5  - Impressão Código Barras");
            System.out.println("6  - Impressão XML SAT");
            System.out.println("7  - Impressão XML Cancelamento SAT");
            System.out.println("8  - Abrir Gaveta Elgin");
            System.out.println("9  - Abrir Gaveta");
            System.out.println("10 - Sinal Sonoro");
            System.out.println("0  - Fechar Conexão e Sair");
            System.out.println("--------------------------------------");

            String escolha = capturarEntrada("Digite a opção desejada: ");

            if (escolha.equals("0")) {
                fecharConexao();
                System.out.println("Encerrando programa. Obrigado!");
                break;
            }

            switch (escolha) {
                case "1":
                    configurarConexao();
                    break;
                case "2":
                    abrirConexao();
                    break;
                case "3":
                    imprimirTexto();
                    ImpressoraDLL.INSTANCE.Corte(3);
                    break;
                case "4":
                    imprimirQRCode();
                    ImpressoraDLL.INSTANCE.Corte(3);
                    break;
                case "5":
                    imprimirCodigoBarras();
                    ImpressoraDLL.INSTANCE.Corte(3);
                    break;
                case "6":
                    imprimirXMLSAT();
                    ImpressoraDLL.INSTANCE.Corte(3);
                    break;
                case "7":
                    imprimirXMLCancelamentoSAT();
                    ImpressoraDLL.INSTANCE.Corte(3);
                    break;
                case "8":
                    abrirGavetaElgin();
                    break;
                case "9":
                    abrirGaveta();
                    break;
                case "10":
                    emitirSinalSonoro();
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
                    break;
            }
        }
        scanner.close();
    }

}