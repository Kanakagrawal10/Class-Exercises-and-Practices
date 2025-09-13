function findDetail(){
    var name = document.getElementById("name"). value;
    if( name === ""){
        alert("Please enter a name");
        return;
    }

    var price = document.getElementById("price").value;
    if(price === ''){
        alert("Please enter a Price");
        return;
    }

    price = parseInt(price);
    if( price <= 0 ){
        alert("Please enter a Price");
        return
    }

    var discount = document.getElementById("discount").value;
    if(discount === ''){
        alert("Please enter a discount");
        return;
    }

    discount = parseInt(discount);
    if(discount < 0 || discount > 100){
        alert("Please enter a discount within 0 to 100");
        return;
    }

    var tax = document.getElementById("tax").value;
    if(tax === ''){
        alert("Please enter a tax");
        return;
    }

    tax = parseInt(tax);
    if(tax === "" || tax < 0 || tax > 100){
        alert("Please enter a tax within 0 to 100");
        return;
    }

    var discountAmount = price * (discount / 100);
    var productPrice = price - discountAmount;
    var taxAmount = productPrice * (tax / 100);
    var total = productPrice + taxAmount;

    document.getElementById("nameTd").innerHTML = name;
    document.getElementById("priceTd").innerHTML = price;
    document.getElementById("discountTd").innerHTML = discount;
    document.getElementById("taxTd").innerHTML = tax;


}