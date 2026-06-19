package application;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import model.dao.DAOFactory;
import model.dao.LancamentoDAO;
import model.dao.TipoMovimentoDAO;
import model.entities.Gastos;
import model.entities.Lancamento;
import model.entities.TipoMovimento;
import model.entities.Valor;
import model.enumeration.FormaPagamento;

public class App {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		LancamentoDAO lancamentoDAO = DAOFactory.createLancamentoDAO();
		TipoMovimentoDAO tipoMovimentoDAO = DAOFactory.createTipoMovimentoDAO();
		Gastos gastos = new Gastos();
		int opcao = -1;

		while (opcao != 0) {

			System.out.println("\n=====MENU PRINCIPAL=====");
			System.out.println("1 - Inserir lançamento");
			System.out.println("2 - Atualizar lançamento");
			System.out.println("3 - Deletar lançamento");
			System.out.println("4 - Buscar lançamento por ID");
			System.out.println("5 - Listar todos os lançamentos");
			System.out.println("6 - Relatório por período");
			System.out.println("7 - Inserir tipo de movimento");
			System.out.println("8 - Listar tipos de movimento");
			System.out.println("9 - Listar todos os gastos");
			System.out.println("10 - Somar todos os gastos");
			System.out.println("11 - Deletar tipo de movimento");
			System.out.println("0 - Sair");
			System.out.print("Opção: ");
			opcao = scanner.nextInt();
			scanner.nextLine();

			switch (opcao) {

			case 1:
				System.out.println("\n---INSERIR LANÇAMENTO---");

				List<TipoMovimento> tipos = tipoMovimentoDAO.findAll();
				for (TipoMovimento tipo : tipos) {
					System.out.println(tipo.getId() + " - " + tipo.getDescricao());
				}
				System.out.print("ID do tipo: ");
				int tipoId = scanner.nextInt();
				scanner.nextLine();
				TipoMovimento tipoSelecionado = tipoMovimentoDAO.findById(tipoId);

				System.out.print("Data (yyyy-MM-dd): ");
				Date data = Date.valueOf(scanner.nextLine());

				System.out.print("Descrição: ");
				String descricao = scanner.nextLine();

				System.out.print("Valor: ");
				double valor = scanner.nextDouble();
				scanner.nextLine();

				System.out.println("Forma de pagamento: 1-DINHEIRO  2-PIX  3-CARTAO  4-OUTRO");
				System.out.print("Opção: ");
				int opcaoPagamento = scanner.nextInt();
				scanner.nextLine();
				FormaPagamento formaPagamento;

				switch (opcaoPagamento) {
				case 1:
					formaPagamento = FormaPagamento.DINHEIRO;
					break;
				case 2:
					formaPagamento = FormaPagamento.PIX;
					break;
				case 3:
					formaPagamento = FormaPagamento.CARTAO;
					break;
				default:
					formaPagamento = FormaPagamento.OUTRO;
				}

				System.out.print("Quantidade de parcelas: ");
				int parcelas = scanner.nextInt();
				scanner.nextLine();

				System.out.print("Vencimento (yyyy-MM-dd): ");
				Date vencimento = Date.valueOf(scanner.nextLine());

				System.out.print("Já foi debitado? (s/n): ");
				boolean foiDebitado = scanner.nextLine().equalsIgnoreCase("s");

				Lancamento novoLancamento = new Lancamento(null, data, tipoSelecionado, descricao, new Valor(valor),
						formaPagamento, parcelas, vencimento, foiDebitado);
				lancamentoDAO.insert(novoLancamento);

				System.out.println("Lançamento inserido! ID: " + novoLancamento.getId());
				break;

			case 2:
				System.out.println("\n---ATUALIZAR LANÇAMENTO---");

				System.out.print("ID do lançamento: ");
				int idAtualizar = scanner.nextInt();
				scanner.nextLine();

				Lancamento lancamentoAtualizar = lancamentoDAO.findById(idAtualizar);

				if (lancamentoAtualizar == null) {
					System.out.println("Erro: ID " + idAtualizar + " não encontrado.");
				} else {
					List<TipoMovimento> tiposAtualizar = tipoMovimentoDAO.findAll();
					for (TipoMovimento tipo : tiposAtualizar) {
						System.out.println(tipo.getId() + " - " + tipo.getDescricao());
					}
					System.out.print("Novo tipo (ID): ");
					lancamentoAtualizar.setTipo(tipoMovimentoDAO.findById(scanner.nextInt()));
					scanner.nextLine();

					System.out.print("Nova data (yyyy-MM-dd): ");
					lancamentoAtualizar.setData(Date.valueOf(scanner.nextLine()));

					System.out.print("Nova descrição: ");
					lancamentoAtualizar.setDescricao(scanner.nextLine());

					System.out.print("Novo valor: ");
					lancamentoAtualizar.setValor(new Valor(scanner.nextDouble()));
					scanner.nextLine();

					System.out.println("Forma de pagamento: 1-DINHEIRO  2-PIX  3-CARTAO  4-OUTRO");
					System.out.print("Opção: ");
					int opcaoPagamentoAtualizar = scanner.nextInt();
					scanner.nextLine();
					switch (opcaoPagamentoAtualizar) {
					case 1:
						lancamentoAtualizar.setFormaPagamento(FormaPagamento.DINHEIRO);
						break;
					case 2:
						lancamentoAtualizar.setFormaPagamento(FormaPagamento.PIX);
						break;
					case 3:
						lancamentoAtualizar.setFormaPagamento(FormaPagamento.CARTAO);
						break;
					default:
						lancamentoAtualizar.setFormaPagamento(FormaPagamento.OUTRO);
					}

					System.out.print("Quantidade de parcelas: ");
					lancamentoAtualizar.setQuantidadeParcelas(scanner.nextInt());
					scanner.nextLine();

					System.out.print("Novo vencimento (yyyy-MM-dd): ");
					lancamentoAtualizar.setVencimento(Date.valueOf(scanner.nextLine()));

					System.out.print("Debitado? (s/n): ");
					lancamentoAtualizar.setDebitado(scanner.nextLine().equalsIgnoreCase("s"));

					lancamentoDAO.update(lancamentoAtualizar);
					System.out.println("Atualizado com sucesso!");
				}
				break;

			case 3:
				System.out.println("\n---DELETAR LANÇAMENTO---");

				System.out.print("ID do lançamento: ");
				int idDeletar = scanner.nextInt();
				scanner.nextLine();

				if (lancamentoDAO.findById(idDeletar) == null) {
					System.out.println("Erro: ID " + idDeletar + " não encontrado.");
				} else {
					lancamentoDAO.deleteById(idDeletar);
					System.out.println("Deletado!");
				}
				break;

			case 4:
				System.out.println("\n---BUSCAR POR ID---");

				System.out.print("ID: ");
				int idBuscar = scanner.nextInt();
				scanner.nextLine();
				Lancamento lancamentoBuscado = lancamentoDAO.findById(idBuscar);

				if (lancamentoBuscado == null) {
					System.out.println("Não encontrado.");
				} else {
					System.out.println(lancamentoBuscado);
				}
				break;

			case 5:
				System.out.println("\n---TODOS OS LANÇAMENTOS---");

				List<Lancamento> listaLancamentos = lancamentoDAO.findAll();
				if (listaLancamentos.isEmpty()) {
					System.out.println("Nenhum lançamento cadastrado.");
				} else {
					for (Lancamento lancamento : listaLancamentos) {
						System.out.println(lancamento.getId() + " | "
								+ new java.text.SimpleDateFormat("dd/MM/yyyy").format(lancamento.getData()) + " | "
								+ lancamento.getTipo().getDescricao() + " | " + lancamento.getDescricao() + " | R$ "
								+ lancamento.getValor().getValor() + " | " + lancamento.getFormaPagamento()
								+ " | Debitado: " + lancamento.getDebitado());
					}
				}
				break;

			case 6:
				System.out.println("\n---RELATÓRIO POR PERÍODO---");

				System.out.print("Data início (yyyy-MM-dd): ");
				Date dataInicio = Date.valueOf(scanner.nextLine());
				System.out.print("Data fim (yyyy-MM-dd): ");
				Date dataFim = Date.valueOf(scanner.nextLine());

				List<String> lancamentosPeriodo = gastos.calcularGastosPeriodo(dataInicio, dataFim);
				if (lancamentosPeriodo.isEmpty()) {
					System.out.println("Nenhum lançamento no período.");
				} else {
					for (String linha : lancamentosPeriodo) {
						System.out.println(linha);
					}
					System.out.printf("TOTAL: R$ %.2f%n", gastos.somarGastos(lancamentosPeriodo));
				}
				break;

			case 7:
				System.out.println("\n---INSERIR TIPO DE MOVIMENTO---");

				System.out.print("Descrição: ");
				String descricaoTipo = scanner.nextLine();
				TipoMovimento novoTipo = new TipoMovimento(null, descricaoTipo);
				tipoMovimentoDAO.insert(novoTipo);
				System.out.println("Tipo inserido! ID: " + novoTipo.getId());
				break;

			case 8:
				System.out.println("\n---TIPOS DE MOVIMENTO---");

				List<TipoMovimento> listaTipos = tipoMovimentoDAO.findAll();
				for (TipoMovimento tipo : listaTipos) {
					System.out.println(tipo.getId() + " - " + tipo.getDescricao());
				}
				break;

			case 9:
				System.out.println("\n---LISTAR TODOS OS GASTOS---");

				List<String> todosGastos = gastos.listarGastos();
				if (todosGastos.isEmpty()) {
					System.out.println("Nenhum gasto cadastrado.");
				} else {
					for (String linha : todosGastos) {
						System.out.println(linha);
					}
					System.out.printf("TOTAL: R$ %.2f%n", gastos.somarGastos(todosGastos));
				}
				break;

			case 10:
				System.out.println("\n---SOMAR GASTOS---");
				System.out.println("Somar por: 1-Todos  2-Período");
				System.out.print("Opção: ");
				int opcaoTipoSoma = scanner.nextInt();
				scanner.nextLine();

				List<String> listaParaSomar;
				if (opcaoTipoSoma == 2) {
					System.out.print("Data início (yyyy-MM-dd): ");
					Date dataInicioSoma = Date.valueOf(scanner.nextLine());
					System.out.print("Data fim (yyyy-MM-dd): ");
					Date dataFimSoma = Date.valueOf(scanner.nextLine());
					listaParaSomar = gastos.calcularGastosPeriodo(dataInicioSoma, dataFimSoma);
				} else {
					listaParaSomar = gastos.listarGastos();
				}

				if (listaParaSomar.isEmpty()) {
					System.out.println("Nenhum lançamento encontrado.");
				} else {
					System.out.printf("TOTAL: R$ %.2f%n", gastos.somarGastos(listaParaSomar));
				}
				break;

			case 11:
				System.out.println("\n---DELETAR TIPO DE MOVIMENTO---");

				List<TipoMovimento> tiposDeletar = tipoMovimentoDAO.findAll();
				for (TipoMovimento tipo : tiposDeletar) {
					System.out.println(tipo.getId() + " - " + tipo.getDescricao());
				}
				System.out.print("ID do tipo: ");
				int idTipoDeletar = scanner.nextInt();
				scanner.nextLine();

				if (tipoMovimentoDAO.findById(idTipoDeletar) == null) {
					System.out.println("Erro: ID " + idTipoDeletar + " não encontrado.");
				} else {
					tipoMovimentoDAO.deleteById(idTipoDeletar);
					System.out.println("Tipo deletado!");
				}
				break;

			case 0:
				System.out.println("Encerrando...");
				break;

			default:
				System.out.println("Opção inválida.");
			}
		}
		scanner.close();
	}
}