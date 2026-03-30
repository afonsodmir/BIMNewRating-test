$('#SELECT_TIPOE').on('change', function() {
	 $('#C2COD').val($('#SELECT_TIPOE').find(":selected").val());
	 $('#form_RA2080').submit();
});
