// Call the dataTables jQuery plugin
$(document).ready(function() {
  cargarUsuarios();
  $('#usuarios').DataTable();

  actualizarEmailUsuario();

});

function actualizarEmailUsuario() {
    document.getElementById('txt-email-usuario').outerHTML = localStorage.getItem("email");
}

async function cargarUsuarios(){
    const request = await fetch('api/usuarios', {
      method: 'GET',
      headers: {
          'Accept': 'application/json',
          'Content-Type': 'application/json',
          'Authorization': localStorage.getItem('token'),
      }
    });
    const usuarios = await request.json();
    console.log(usuarios);
    listHtml = '';

    for (let usuario of usuarios){

        let botonEliminar = '<a href="#" onclick="eliminarUsuario('+usuario.id+')" class="btn btn-danger btn-circle btn-sm"><i class="fas fa-trash"></i></a>';

        let telefono = usuario.telefono == null ? '-' :usuario.telefono;

        let usuarioHtml =
            '<tr><td>'+usuario.id+'</td>' +
            '<td>'+usuario.nombre+'</td>' +
            '<td>'+usuario.email+'</td' +
            '><td>'+telefono+'</td>' +
            '<td>'+botonEliminar+'</td></tr>'
        listHtml += usuarioHtml;
    }

    document.querySelector('#usuarios tbody').outerHTML = listHtml;

}

async function eliminarUsuario (id){

    if (!confirm('Are you sure you want to delete this usuario?'))
        return;

    const request = await fetch('api/usuarios/' + id, {
        method: 'DELETE',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json',
            'Authorization': localStorage.getItem('token'),
        }
    });

    location.reload();

}