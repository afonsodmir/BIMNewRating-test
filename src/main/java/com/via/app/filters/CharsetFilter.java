package com.via.app.filters;

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

public class CharsetFilter implements Filter {
	private String encoding;

	public void init(FilterConfig config) throws ServletException {
		encoding = config.getInitParameter("requestEncoding");

		if (encoding == null)
			encoding = "UTF-8";
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		// Respect the client-specified character encoding
		// (see HTTP specification section 3.4.1)
		
		String xxx = "";
		if (request instanceof HttpServletRequest) {
			HttpServletRequest hsr = (HttpServletRequest) request;
			xxx = hsr.getRequestURI();

		}

		if (!(xxx.contains("/css") || xxx.contains("/img") || xxx.contains("/js"))) {
			if (null == request.getCharacterEncoding())
				request.setCharacterEncoding(encoding);

			/**
			 * Set the default response content type and encoding
			 */
			response.setContentType("text/html; charset=UTF-8");
		}

		if (chain != null)
			chain.doFilter(request, response);
	}
	
	public void destroy() {
	}
}
