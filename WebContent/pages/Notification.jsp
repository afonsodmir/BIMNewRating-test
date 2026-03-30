<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.via.app.arq.Sessao"%>
<script src="../js/Common/Notification.js"></script>  
<div id="VIAAPP_mod_popup_notification" class="VIAAPP_mod_popup_notification">
    <div class="popup Hidde_popup">
        <div class="content">
            <div class="header">
                <div class="close_popup" id = "close_popup" ><svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 770 770">
                        <path
                            d="M412.58,385l92.48-92.48a19.5,19.5,0,1,0-27.58-27.58L385,357.42l-92.48-92.48a19.5,19.5,0,1,0-27.58,27.58L357.42,385l-92.48,92.48a19.5,19.5,0,1,0,27.58,27.58L385,412.58l92.48,92.48a19.5,19.5,0,1,0,27.58-27.58Zm5.12-48.31,41.44-41.44a4,4,0,1,1,5.66,5.66l-41.44,41.44a4,4,0,0,1-5.66-5.66Zm-6.39,17.71-9,9a4,4,0,1,1-5.66-5.66l9-9a4,4,0,1,1,5.66,5.66Z">
                        </path>
                    </svg></div>
            </div>
            <div class="body">
                <p class="message" id="popup_msg"></p>
                
                <button id="closePopupButton">Fechar</button>
                
            
            </div>
        </div>
    </div>
</div>

<% Sessao errorMsg = (Sessao) session.getAttribute("Login"); %>
<% if (errorMsg != null && !errorMsg.getMsgErro().trim().isEmpty()) { %>
    <input type="hidden" name="ErrorMsg" value="<%=errorMsg.getMsgErro() %>">
<% } %>





