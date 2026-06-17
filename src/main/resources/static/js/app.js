function searchAndFilterProducts() {

    let keyword =
        document.getElementById(
            "searchBox"
        ).value.toLowerCase();

    let category =
        document.getElementById(
            "category"
        ).value;

    fetch('/products')
        .then(response => response.json())
        .then(products => {

            let filteredProducts =
                products.filter(product => {

                    let matchesKeyword =
                        keyword === "" ||
                        product.name
                            .toLowerCase()
                            .includes(keyword);

                    let matchesCategory =
                        category === "" ||
                        product.category === category;

                    return matchesKeyword &&
                        matchesCategory;
                });

            loadTable(filteredProducts);
        });
}