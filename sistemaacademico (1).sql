-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Tempo de geração: 19/05/2026 às 18:58
-- Versão do servidor: 10.4.32-MariaDB
-- Versão do PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Banco de dados: `sistemaacademico`
--

-- --------------------------------------------------------

--
-- Estrutura para tabela `aluno`
--

CREATE TABLE `aluno` (
  `rgm` varchar(20) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `data_nascimento` varchar(10) NOT NULL,
  `cpf` varchar(14) NOT NULL,
  `email` varchar(100) DEFAULT NULL,
  `endereco` varchar(150) DEFAULT NULL,
  `municipio` varchar(50) DEFAULT NULL,
  `uf` varchar(2) DEFAULT NULL,
  `celular` varchar(15) DEFAULT NULL,
  `curso` varchar(100) DEFAULT NULL,
  `campus` varchar(50) DEFAULT NULL,
  `periodo` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `aluno`
--

INSERT INTO `aluno` (`rgm`, `nome`, `data_nascimento`, `cpf`, `email`, `endereco`, `municipio`, `uf`, `celular`, `curso`, `campus`, `periodo`) VALUES
('654654', 'jorge luiz', '24/12/2001', '475.154.515-41', 'sdfgsfd', 'swadfga', 'gwedfg', 'AC', '(12)12121-2112', 'Análise e Desenvolvimento de Sistemas', 'Tatuapé', 'Matutino'),
('6546588', 'jorge lu', '24/12/2001', '475.351.188-01', '9b2jorgeluizvergilio@gmail.com', 'fatec', 'guarulhos', 'SP', '(11)98944-2417', 'Ciência da Computação', 'Liberdade', 'Vespertino');

-- --------------------------------------------------------

--
-- Estrutura para tabela `notas_faltas`
--

CREATE TABLE `notas_faltas` (
  `id` int(11) NOT NULL,
  `aluno_rgm` varchar(20) DEFAULT NULL,
  `disciplina` varchar(100) NOT NULL,
  `semestre` varchar(10) NOT NULL,
  `nota` decimal(4,2) NOT NULL,
  `faltas` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `notas_faltas`
--

INSERT INTO `notas_faltas` (`id`, `aluno_rgm`, `disciplina`, `semestre`, `nota`, `faltas`) VALUES
(10, '654654', 'Programação Orientada a Objetos', '2024-1', 0.00, 5),
(11, '654654', 'Programação Orientada a Objetos', '2024-1', 0.00, 5),
(12, '654654', 'Programação Orientada a Objetos', '2025-2', 1.50, 6),
(13, '654654', 'Programação Orientada a Objetos', '2024-1', 0.00, 5),
(14, '654654', 'Programação Orientada a Objetos', '2024-1', 0.00, 5);

--
-- Índices para tabelas despejadas
--

--
-- Índices de tabela `aluno`
--
ALTER TABLE `aluno`
  ADD PRIMARY KEY (`rgm`);

--
-- Índices de tabela `notas_faltas`
--
ALTER TABLE `notas_faltas`
  ADD PRIMARY KEY (`id`),
  ADD KEY `aluno_rgm` (`aluno_rgm`);

--
-- AUTO_INCREMENT para tabelas despejadas
--

--
-- AUTO_INCREMENT de tabela `notas_faltas`
--
ALTER TABLE `notas_faltas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- Restrições para tabelas despejadas
--

--
-- Restrições para tabelas `notas_faltas`
--
ALTER TABLE `notas_faltas`
  ADD CONSTRAINT `notas_faltas_ibfk_1` FOREIGN KEY (`aluno_rgm`) REFERENCES `aluno` (`rgm`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
