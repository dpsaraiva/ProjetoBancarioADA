import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class BancoDeDados {

    private Path caminhoArquivo;

    public BancoDeDados(Object obj, String cpf) {
        try {
            if (obj instanceof Usuario) {
                caminhoArquivo = getPath(obj, cpf);

            } else if (obj instanceof Conta) {
                caminhoArquivo = getPath(obj, cpf);

            } else if (obj instanceof Operacao) {
                caminhoArquivo = getPath(obj, cpf);

            } else {
                throw new IllegalArgumentException("Tipo de objeto não suportado: " + obj.getClass().getSimpleName());
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao obter o caminho do arquivo", e);
        }
    }


    public boolean usuarioCadastrado(Usuario usuario) {
        // Define o nome do arquivo com base no CPF
        String nomeArquivo = "usuario_" + usuario.getCpf() + ".txt";

        // Caminho do arquivo (ajuste o caminho base conforme seu projeto)
        Path caminhoArquivo = Paths.get("arquivos", nomeArquivo);

        // Verifica se o arquivo já existe
        return Files.exists(caminhoArquivo);
    }

    public static boolean contaCadastrada(String cpf) {
        // Define o nome do arquivo com base no CPF
        String nomeArquivo = "conta_" + cpf + ".txt";

        // Caminho do arquivo (ajuste o caminho base conforme seu projeto)
        Path caminhoArquivo = Paths.get("arquivos", nomeArquivo);

        // Verifica se o arquivo já existe
        return Files.exists(caminhoArquivo);
    }

    public void criarTxt() {
        try {
            if (!Files.exists(caminhoArquivo)) {
                Files.createFile(caminhoArquivo);
            }
        } catch (IOException e) {
            System.err.println("Erro ao criar o arquivo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void add(Object object){
        try (BufferedWriter writer = Files.newBufferedWriter(caminhoArquivo, StandardOpenOption.APPEND)){
            writer.write(object.toString());
            writer.newLine();
        }catch (IOException ioException){
            throw new RuntimeException("Erro ao escrever no arquivo", ioException);
        }
    }

    public static void listarTransacoes(String cpf) {
        String nomeArquivo = "transacao_" + cpf + ".txt";
        Path caminho = Paths.get("arquivos", nomeArquivo);

        if (!Files.exists(caminho)) {
            System.out.println("Nenhuma transação encontrada para o CPF: " + cpf);
            return;
        }

        DateTimeFormatter formatterData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm:ss");

        List<String> linhas = new ArrayList<>();
        double limite = 0.0;

        // Lê todas as linhas do arquivo
        try (BufferedReader reader = Files.newBufferedReader(caminho)) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                linhas.add(linha);
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo de transações: " + e.getMessage());
            return;
        }

        // Reverte a ordem das transações (da mais recente para a mais antiga)
        Collections.reverse(linhas);

        // Cabeçalho do extrato
        System.out.println("********************* Extrato da Conta *********************");
        System.out.printf("%-13s %-16s %-11s %-12s %s%n", "Data", "Hora", "Tipo", "Valor", "Saldo");

        for (String linha : linhas) {
            String[] partes = linha.split(",");

            if (partes.length >= 5) {
                String tipo = partes[0].trim();
                double valor = Double.parseDouble(partes[1].trim());
                LocalDateTime dataHora = LocalDateTime.parse(partes[2].trim());
                double saldo = Double.parseDouble(partes[3].trim());
                limite = Double.parseDouble(partes[4].trim()); // Pega o último valor de limite (será o da linha mais recente)

                String data = dataHora.format(formatterData);
                String hora = dataHora.format(formatterHora);

                System.out.printf(Locale.forLanguageTag("pt-BR"),
                        "%-13s %-16s %-11s %10.2f %12.2f%n",
                        data, hora, tipo, valor, saldo);
            }
        }

        // Rodapé do extrato
        System.out.printf("%nSeu limite de Cheque especial é de R$ %.2f%n", limite);
        System.out.println("Para utilizá-lo, escolha a opção 3 do menu.");
        System.out.println("************************************************************");
    }


    public static double getSaldoConta(String cpf) {
        String nomeArquivo = "transacao_" + cpf + ".txt";
        Path caminho = Paths.get("arquivos", nomeArquivo);

        try (BufferedReader reader = Files.newBufferedReader(caminho)) {
            String linha;
            String ultimaLinha = null;

            // Percorre todas as linhas e mantém a última
            while ((linha = reader.readLine()) != null) {
                ultimaLinha = linha;
            }

            if (ultimaLinha != null) {
                String[] partes = ultimaLinha.split(",");

                if (partes.length >= 3) {
                    return Double.parseDouble(partes[3].trim()); // Retorna o terceiro elemento
                } else {
                    throw new IllegalStateException("Linha não possui 3 campos ou mais.");
                }
            } else {
                throw new IllegalStateException("Arquivo está vazio.");
            }

        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler o arquivo: " + nomeArquivo, e);
        }
    }


    static void atualizarSaldoConta(String tipoOperacao, String cpf, double valor) {
        double saldo = getSaldoConta(cpf);
        double novoSaldo = saldo + valor;
        Operacao operacao = new Operacao(tipoOperacao, valor, LocalDateTime.now(), novoSaldo, ContaCorrente.getChequeEspecial());
        BancoDeDados bd = new BancoDeDados(operacao, cpf);
        bd.add(operacao);
    }


    private Path getPath(Object obj, String cpf) throws IOException {
        String nomeArquivo;

        if (obj instanceof Usuario) {
            Usuario usuario = (Usuario) obj;
            nomeArquivo = "usuario_" + cpf + ".txt";

        } else if (obj instanceof Conta) {
            Conta conta = (Conta) obj;
            nomeArquivo = "conta_" + cpf + ".txt"; // CPF do dono da conta

        } else if (obj instanceof Operacao) {
            Operacao operacao = (Operacao) obj;
            nomeArquivo = "transacao_" + cpf + ".txt";

        } else {
            throw new IllegalArgumentException("Tipo de objeto não suportado: " + obj.getClass().getSimpleName());
        }

        // Cria o caminho completo
        Path caminho = Paths.get( "arquivos", nomeArquivo);

        // Garante que a pasta exista
        if (!Files.exists(caminho.getParent())) {
            Files.createDirectories(caminho.getParent());
        }

        return caminho;
    }

}
