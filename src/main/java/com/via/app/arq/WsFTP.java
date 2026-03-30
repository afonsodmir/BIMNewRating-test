package com.via.app.arq;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;

import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WsFTP {

	FTPClient ftp = new FTPClient();
	int reply;

	static final Logger debugLogFtp = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = WsFTP.class.getSimpleName();

	public boolean connect(String username, String password, String ip,int port) {

		boolean toRet = false;

		try {
			ftp.connect(ip,port);
			ftp.login(username, password);
			reply = ftp.getReplyCode();

			if (FTPReply.isPositiveCompletion(reply)) {
				debugLogFtp.info("[{}] FTP connected",CLASS_NAME);
				toRet = true;

			} else {
				System.out.println("Connection Failed");
				debugLogFtp.error("[{}] Connection Failed",CLASS_NAME);
				ftp.disconnect();
				toRet = false;
			}

			ftp.enterLocalPassiveMode();
			ftp.setFileType(FTP.BINARY_FILE_TYPE);
		} catch (SocketException ex) {
			debugLogFtp.error("[{}] Socket Exception: {} " ,this.getClass().getName() , ex.getMessage());
			toRet = false;

		} catch (IOException ex) {
			debugLogFtp.error("[{}] IO Exception: {} " ,this.getClass().getName(), ex.getMessage());
			toRet = false;
		}

		return toRet;
	}


	public boolean download(String outputPath, String inputPath) {

		boolean toRet = false;

		try {
			File file = new File(outputPath);

			if (file.exists()) {
				debugLogFtp.error("[{}] File alrdey exists!",CLASS_NAME);
				toRet = false;
			}

			FileOutputStream dfile = new FileOutputStream(file);
			toRet = ftp.retrieveFile(inputPath, dfile);
			showServerReply();
			dfile.close();

			if (toRet) {
				debugLogFtp.info("[{}] File downloaded to : {}",CLASS_NAME,outputPath );
			} else {
				debugLogFtp.info("[{}] File failed to download",CLASS_NAME);
			}

		} catch (IOException e) {
			debugLogFtp.error(
					"[{}] File failed to download, IOexception : {}",CLASS_NAME , e.getMessage());
			toRet = false;
		}
		return toRet;
	}

	public boolean upload(String inputPath, String outputPath) {

		debugLogFtp.debug("[{}] inputPath: {} " ,this.getClass().getName(), inputPath);
		debugLogFtp.debug("[{}] outputPath: {} " ,this.getClass().getName(),outputPath);

		boolean toRet = false;

		try {
			File file = new File(inputPath);

			if (!file.exists()) {
				debugLogFtp.error("[{}] File does not exists!",CLASS_NAME);
				toRet = false;
			}

			InputStream dfile = new FileInputStream(file);
			toRet = ftp.storeFile(outputPath, dfile);
			showServerReply();
			dfile.close();
			
			if (toRet) {
				debugLogFtp.info("[{}] File upload to : {} ",this.getClass().getName(),outputPath);
			} else {
				debugLogFtp.info("[{}] File failed to upload",CLASS_NAME);
			}

		} catch (IOException e) {
			debugLogFtp
					.error("[{}] File failed to u, IOexception : {} ",this.getClass().getName(), e.getMessage());
			toRet = false;
			e.printStackTrace();
		}
		return toRet;
	}

	public boolean changeDirectory(String path, String folder, boolean create) {

		try {
			ftp.changeWorkingDirectory(path);
			if (ftp.getReplyCode() == 550) {
				debugLogFtp.info("[{}] Path not found : {} " ,this.getClass().getName(), path);
				return false;
			}

			ftp.changeWorkingDirectory(folder);
			if (ftp.getReplyCode() == 550) {
				if (create && ftp.makeDirectory(folder)) {
					ftp.changeWorkingDirectory(folder);
					if (ftp.getReplyCode() == 550) {
						debugLogFtp.info("[{}] Folder not found : {} " ,this.getClass().getName(), folder);
						return false;
					}
				} else {
					debugLogFtp.info("[{}] Folder not created : {} " ,this.getClass().getName(), folder);
					return false;
				}
			}
		} catch (IOException e) {
			debugLogFtp.error("[{}] File failed to change directory, IOexception : {} "
			,this.getClass().getName(), e.getMessage());
			e.printStackTrace();
			return false;
		}

		return true;
	}

	public boolean disconnect() {

		boolean toRet = false;

		try {
			ftp.disconnect();
			debugLogFtp.info("[{}] FTP disconnected",CLASS_NAME);
			toRet = true;

		} catch (IOException e) {
			debugLogFtp.error(
					"[{}] FTP failed to disconnect, IOexception : {} " ,this.getClass().getName(), e.getMessage());
			toRet = false;
		}
		return toRet;
	}
	
    private void showServerReply() {
        String[] replies = ftp.getReplyStrings();
        if (replies != null && replies.length > 0) {
            for (String aReply : replies) {
                debugLogFtp.info("[{}] FTP_SERVER: {}  " ,this.getClass().getName(), aReply);
            }
        }
    }
}
