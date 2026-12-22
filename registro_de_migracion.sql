-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 12-04-2024 a las 05:01:38
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `registro_de_migracion`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `registro_de_datos`
--

CREATE TABLE `registro_de_datos` (
  `idRegistro` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `fecha` date NOT NULL,
  `hora` time NOT NULL,
  `registro` varchar(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `registro_de_datos`
--

INSERT INTO `registro_de_datos` (`idRegistro`, `nombre`, `fecha`, `hora`, `registro`) VALUES
(1, 'Marlon', '2024-04-04', '20:25:00', 'Entrada');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tb_regis`
--

CREATE TABLE `tb_regis` (
  `id` int(11) NOT NULL,
  `nombre` varchar(30) NOT NULL,
  `nacionalidad` varchar(20) NOT NULL,
  `numero_pasaporte` int(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `tb_regis`
--

INSERT INTO `tb_regis` (`id`, `nombre`, `nacionalidad`, `numero_pasaporte`) VALUES
(1, 'Marlon', 'Salvadoreña', 121212);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tb_usu`
--

CREATE TABLE `tb_usu` (
  `idUsuario` int(11) NOT NULL,
  `usuario` varchar(30) NOT NULL,
  `password` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `tb_usu`
--

INSERT INTO `tb_usu` (`idUsuario`, `usuario`, `password`) VALUES
(1, 'Diego', 'diego'),
(2, 'Eduardo', 'guayo'),
(3, 'Fernando', 'fernando');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `registro_de_datos`
--
ALTER TABLE `registro_de_datos`
  ADD PRIMARY KEY (`idRegistro`);

--
-- Indices de la tabla `tb_regis`
--
ALTER TABLE `tb_regis`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `tb_usu`
--
ALTER TABLE `tb_usu`
  ADD PRIMARY KEY (`idUsuario`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `registro_de_datos`
--
ALTER TABLE `registro_de_datos`
  MODIFY `idRegistro` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `tb_regis`
--
ALTER TABLE `tb_regis`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `tb_usu`
--
ALTER TABLE `tb_usu`
  MODIFY `idUsuario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
