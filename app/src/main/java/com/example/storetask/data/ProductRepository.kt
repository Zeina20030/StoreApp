package com.example.storetask.data

object ProductRepository {
    suspend fun getProducts(): List<Product> {
        return listOf(
            Product(
                id = 1,
                title = "Wireless Headphones",
                price = 499.99,
                description = "Noise cancelling wireless headphones.",
                images = listOf("https://plus.unsplash.com/premium_photo-1679513691474-73102089c117?q=80&w=1113&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D")
            ),
            Product(
                id = 2,
                title = "Smartphone",
                price = 999.99,
                description = "Latest Android flagship with amazing camera.",
                images = listOf("https://images.unsplash.com/photo-1598327105666-5b89351aff97?q=80&w=627&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D")
            ),
            Product(
                id = 3,
                title = "Fitness Watch",
                price = 199.99,
                description = "Track your steps, heart rate, and more.",
                images = listOf("https://plus.unsplash.com/premium_photo-1713194200970-be987379c3ef?q=80&w=1170&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D")
            ),
            Product(
                id = 4,
                title = "Gaming Laptop",
                price = 1499.99,
                description = "Powerful gaming laptop with RTX graphics.",
                images = listOf("https://images.unsplash.com/photo-1640955014216-75201056c829?q=80&w=1032&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D")
            ),
            Product(
                id = 5,
                title = "Bluetooth Speaker",
                price = 129.99,
                description = "Portable speaker with deep bass and clear sound.",
                images = listOf("https://images.unsplash.com/photo-1589003077984-894e133dabab?q=80&w=1074&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D")
            ),
            Product(
                id = 6,
                title = "E-Reader",
                price = 249.99,
                description = "Read your favorite books on this e-ink screen.",
                images = listOf("https://images.unsplash.com/photo-1594498257673-9f36b767286c?q=80&w=1170&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D")
            )
        )
    }
}

