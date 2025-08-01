
A simple tree structure navigation app built with **Jetpack Compose**, supporting recursive navigation, creation/deletion of nodes, and persistent storage using **DataStore**.

-  Tree structure of nodes (each node has a name, parent, and children).
-  Recursive navigation: navigate deep into child nodes.
-  Add and remove child nodes at any level.
-  Persistent local storage with DataStore – tree is restored on app restart.
-  Ethereum-style node naming – last 20 bytes of SHA-256 hash.
-  Built using Jetpack Compose only (no XML).

##  Tech Stack

- Kotlin
- Jetpack Compose
- Navigation Compose
- DataStore
- Gson
- SHA-256 hashing


##  Getting Started

```bash
git clone https://github.com/zelshenhab/treeapp.git
cd treeapp
