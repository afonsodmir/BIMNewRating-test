package com.via.app.arq;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedHashMap;

import jakarta.inject.Inject;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.commons.fileupload2.core.DiskFileItemFactory;
import org.apache.commons.fileupload2.core.DiskFileItemFactory;
import org.apache.commons.fileupload2.core.FileItem;
import org.apache.commons.fileupload2.core.FileUploadException;
import org.apache.commons.io.FilenameUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.via.app.arq.Sessao;
import via.webservice.params.LoadParameters;

public class UploadServlet extends HttpServlet {

	private String coreSys = "";
	private String paramsLocation = "";


	

	static String uuid = "";
	private static final long serialVersionUID = 1L;
	private static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = UploadServlet.class.getSimpleName();
	private static final int MAX_MEMORY_SIZE = 1024 * 1024 * 2;

	boolean isOk = true;
	static String idComent;
	static String saveFile;
	static String numProcesso;
	static String localFullName;

	static String estado;
	final String NAO_REQUER_VALIDACAO = "N";
	static String nomeOriginal;
	static String localPath;
	public UploadServlet() {
		super();
	}
	
	static boolean checkFileUpload(HttpServletRequest request, HttpServletResponse response, HttpSession session,LinkedHashMap<String, String> digitaParams) throws IOException {
		DiskFileItemFactory factory = DiskFileItemFactory.builder().setPath(new File(System.getProperty("java.io.tmpdir")).toPath()).setBufferSize(MAX_MEMORY_SIZE).get();

		localPath = digitaParams.get("localPath");
		if (localPath == null || "".equals(localPath)) {
			localPath = ".." + File.separator + "Configs" + File.separator + "BIMRating" + File.separator + "FICHEIROS"
					+ File.separator + "BIM Rating" + File.separator;

			logger.info("{}  [{}] {} Pasta de output  ", uuid, CLASS_NAME,localPath);
		}

		Object fileObject = request.getAttribute("fileInput");
		logger.info("{}  [{}] {} File upload Object ", uuid, CLASS_NAME,fileObject);
		if (fileObject == null) {
			// no file
			logger.info("{}  [{}] {} no file  ", uuid, CLASS_NAME);
			return false;
		} else if (fileObject instanceof FileUploadException) {
			// File upload is failed
			logger.info("{}  [{}] File upload is failed ", uuid, CLASS_NAME);
			return false;
		}

		InputStream inputStream = null;

		try {
			FileItem item = (FileItem) fileObject;
			nomeOriginal = FilenameUtils.getName(item.getName());
			inputStream = item.getInputStream();
			logger.info("{}  [{}] {}  Save file: ", uuid, CLASS_NAME,saveFile);
			

			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
			int nRead = 0;
			byte[] data = new byte[4096];
			int length = 0;
			while ((nRead = inputStream.read(data, 0, data.length)) != -1) {
				outputStream.write(data, 0, nRead);
				length += nRead;
			}
			outputStream.flush();
			File file = new File(localPath);
			if (!file.exists()) {
				file.mkdir();
			}

			logger.info("{}  [{}] {} Local: ", uuid, CLASS_NAME,localPath);
			logger.info("{}  [{}] {}  Nome: ", uuid, CLASS_NAME,saveFile);
			logger.info("{}  [{}]  Tamanho: {} bytes ", uuid, CLASS_NAME,length);


			localFullName = localPath + File.separator + saveFile;
			try (FileOutputStream fileOut = new FileOutputStream(new File(localFullName).getAbsoluteFile())) {
				fileOut.write(outputStream.toByteArray(), 0, length);
				fileOut.flush();
			} catch (IOException e) {
				logger.error(e.getMessage());
				throw e;
			}

		} catch (Exception e) {
			e.printStackTrace();
			logger.error(e.getMessage());;
			return false;
		}

		session.setAttribute("sGFICHEIRO", saveFile);
		session.setAttribute("nomeFicheiroOriginal", nomeOriginal);
		return true;
	}
}
