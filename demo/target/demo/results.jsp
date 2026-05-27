<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <h2>Resultado da Simulação</h2>

<p>
    Valor da parcela:
    <strong>
        <%= currency.format(request.getAttribute("installment")) %>
    </strong>
</p>

<p>
    Valor total pago:
    <strong>
        <%= currency.format(request.getAttribute("totalPaid")) %>
    </strong>
</p>

<p>
    Total de juros pagos:
    <strong>
        <%= currency.format(request.getAttribute("totalInterest")) %>
    </strong>
</p>
</body>
</html>