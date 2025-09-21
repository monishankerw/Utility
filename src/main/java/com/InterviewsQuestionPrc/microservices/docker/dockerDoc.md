### Simplified Explanation of Containerization and Dockerization

**1. What is Containerization?**
- **Definition**: Containerization packages all software, dependencies, and infrastructure needed for an application into a single unit called a *container*.
- **Purpose**: Ensures consistency across environments (development, testing, production).
- **Benefit**: Containers are lightweight, portable, and quick to create.

**2. What is Docker?**
- **Definition**: Docker is a popular containerization tool that adheres to the *Open Container Initiative (OCI)* standards.
- **Purpose**: Simplifies application deployment by packaging the app into a *Docker image*.
- **Key Concept**: The Docker image contains the operating system, required software, and the application itself.

**3. How Does Docker Work?**
- **Image Creation**: You build a *Docker image* with all components required for your application.
- **Containers**: Containers are instances created from Docker images and can host:
    - The entire application (not recommended for complex systems).
    - Specific components like app servers, web servers, or databases.

**4. Communication**: Containers can communicate with each other to function as a system.
- Example: An app container can communicate with a database container.

**5. Orchestration Tools**: Tools like *Kubernetes* manage containers by:
- Scaling containers up or down based on demand.
- Replacing failed containers automatically.

**6. Advantages of Docker**:
- **Consistency**: Same environment in dev, test, and production.
- **Portability**: Can run anywhere Docker is installed.
- **Scalability**: Easy to replicate and scale containers.
- **Fault Tolerance**: Orchestrators handle container failures.

**Key Takeaway**: Docker enables the *"Package Once, Deploy Anywhere"* approach, making deployment efficient and consistent.

---

### Multiple-Choice Questions (MCQs)

**1. What does containerization help achieve?**  
a) Faster network speeds  
b) Consistent application behavior across environments  
c) Automatic bug fixes  
d) Free hosting of applications  
**Answer**: b) Consistent application behavior across environments

**2. What is a Docker image?**  
a) A screenshot of a container  
b) A package containing the application and its dependencies  
c) A database server  
d) A physical machine hosting the application  
**Answer**: b) A package containing the application and its dependencies

**3. What is the role of orchestration tools like Kubernetes?**  
a) To manually install software in containers  
b) To monitor and manage the scaling and failure of containers  
c) To design applications  
d) To replace Docker  
**Answer**: b) To monitor and manage the scaling and failure of containers

**4. Which standard does Docker follow?**  
a) Open Container Initiative (OCI)  
b) Docker Universal Protocol (DUP)  
c) Application Packaging Standard (APS)  
d) Cloud Deployment Framework (CDF)  
**Answer**: a) Open Container Initiative (OCI)

**5. What is a key advantage of using Docker?**  
a) Free cloud services  
b) Portability and consistency across environments  
c) Faster coding  
d) Eliminates the need for testing  
**Answer**: b) Portability and consistency across environments

**6. Which of the following is NOT a valid use case for Docker?**  
a) Running the application locally  
b) Deploying applications to production  
c) Designing user interfaces  
d) Isolating dependencies for a project  
**Answer**: c) Designing user interfaces

---
### Simplified Explanation of Docker Architecture and Workflow

**1. Key Components of Docker Architecture**:
1. **Docker Registry**:
    - A central repository for storing Docker images.
    - Can be public (*Docker Hub*) or private.
    - Images can be pulled from or pushed to the registry.

2. **Docker Host**:
    - The machine where Docker Engine (virtualization software) is installed.
    - Manages the lifecycle of containers.
    - Stores images locally after being pulled from the registry.

3. **Docker Client**:
    - A command-line tool to interact with the Docker Engine.
    - Examples of commands:
        - `docker pull <image>`: Downloads an image from the registry.
        - `docker run <image>`: Launches a container from the image.

**2. Docker Workflow**:
1. Install the Docker software on your machine.
2. Use the **Docker Client** to send commands to the **Docker Engine**.
3. Pull pre-built images from the **Docker Registry** using `docker pull`.
4. Run containers based on these images using `docker run`.
5. Create custom images:
    - Write a `Dockerfile` with instructions to build the image.
    - Use `docker build` to create the image.
    - Push the custom image to the registry using `docker push` for sharing.

---

### Multiple-Choice Questions (MCQs)

**1. What is the primary purpose of a Docker registry?**  
a) To store and manage Docker containers  
b) To store and manage Docker images  
c) To execute Docker commands  
d) To host the Docker Engine  
**Answer**: b) To store and manage Docker images

**2. What command is used to download an image from the Docker registry?**  
a) `docker run`  
b) `docker push`  
c) `docker pull`  
d) `docker build`  
**Answer**: c) `docker pull`

**3. What is the role of the Docker Engine?**  
a) A repository for storing images  
b) The virtualization software running on the Docker host  
c) A command-line tool for Docker  
d) A pre-built image for running containers  
**Answer**: b) The virtualization software running on the Docker host

**4. What command is used to launch a container from an image?**  
a) `docker run`  
b) `docker pull`  
c) `docker build`  
d) `docker start`  
**Answer**: a) `docker run`

**5. Where are images stored after being pulled onto the Docker host?**  
a) In a container  
b) Locally on the Docker host  
c) In the Dockerfile  
d) On the Docker registry  
**Answer**: b) Locally on the Docker host

**6. Which component allows you to interact with the Docker Engine?**  
a) Docker Registry  
b) Dockerfile  
c) Docker Client  
d) Docker Container  
**Answer**: c) Docker Client

**7. What is a `Dockerfile` used for?**  
a) Storing Docker commands  
b) Managing container orchestration  
c) Building custom Docker images  
d) Pulling pre-built images from the registry  
**Answer**: c) Building custom Docker images

**8. What command is used to upload an image to the registry?**  
a) `docker push`  
b) `docker run`  
c) `docker save`  
d) `docker upload`  
**Answer**: a) `docker push`

---

### Simplified Explanation: Installing and Running Docker on a Linux Box

1. **Launch a Linux Instance**
    - Go to AWS Console, launch a new EC2 instance, and connect to it using SSH or PuTTY.

2. **Install Docker**
    - Switch to superuser: `sudo -i`
    - Install Docker: `yum install docker -y`
    - Verify installation: `docker --version`

3. **Start Docker Service**
    - Start the Docker engine: `service docker start`
    - Check Docker server information: `docker info`

4. **Run Docker Commands**
    - **List Images**: `docker images` (displays all local Docker images).
    - **Run a Container**:
        - `docker run hello-world`: Pulls the "hello-world" image and runs a container.
        - Output explains the container lifecycle.
    - **Run an Interactive Ubuntu Container**:
        - `docker run -it ubuntu`: Launches an Ubuntu container in interactive terminal mode.
        - Inside the container, you can run Linux commands like `ls` or `pwd`.
        - Exit the container using `exit`.
    - **Pull Specific Images**:
        - Example: `docker pull mysql:5.7` pulls MySQL version 5.7.
        - `docker pull <image>` without a version pulls the latest image.

5. **View Installed Images**
    - Use `docker images` to see all downloaded images and their unique IDs.

---

### Multiple-Choice Questions (MCQs)

**1. Which command is used to install Docker on a Linux instance?**  
a) `sudo install docker`  
b) `apt-get install docker`  
c) `yum install docker`  
d) `install docker-engine`  
**Answer**: c) `yum install docker`

**2. What does the command `docker --version` do?**  
a) Starts the Docker service  
b) Displays the installed Docker version  
c) Pulls a Docker image  
d) Lists all Docker images  
**Answer**: b) Displays the installed Docker version

**3. What must be started before running any Docker commands?**  
a) Docker registry  
b) Docker image  
c) Docker daemon (engine)  
d) Docker client  
**Answer**: c) Docker daemon (engine)

**4. What happens when you run `docker run hello-world` for the first time?**  
a) Launches a container without pulling the image  
b) Pulls the "hello-world" image from Docker Hub and runs a container  
c) Lists all local Docker images  
d) Starts the Docker service  
**Answer**: b) Pulls the "hello-world" image from Docker Hub and runs a container

**5. What does the `-it` option in `docker run -it ubuntu` do?**  
a) Runs the container in the background  
b) Runs the container in interactive mode with a terminal  
c) Stops the container after execution  
d) Lists all available images  
**Answer**: b) Runs the container in interactive mode with a terminal

**6. Which command pulls a specific version of a Docker image?**  
a) `docker run <image>:<version>`  
b) `docker pull <image>:<version>`  
c) `docker build <image>:<version>`  
d) `docker image <image>:<version>`  
**Answer**: b) `docker pull <image>:<version>`

**7. How can you check the number of running containers on a Docker host?**  
a) `docker ps`  
b) `docker images`  
c) `docker run`  
d) `docker info`  
**Answer**: d) `docker info`

**8. What does the command `docker images` do?**  
a) Runs a container from an image  
b) Lists all containers  
c) Lists all Docker images on the local system  
d) Pulls a new image from the registry  
**Answer**: c) Lists all Docker images on the local system

---

### Simplified Explanation: Running an NGINX Container and Accessing it Locally

#### Key Steps:

1. **Learn about Docker Run Options**
    - Use `docker run --help` to see all available options for running containers.
    - Common options:
        - `-d`: Detach mode (runs the container in the background).
        - `-it`: Interactive mode with terminal.
        - `-p`: Publish a container port to the host (e.g., `-p 80:80` maps container port 80 to host port 80).

2. **Launch an NGINX Container**
    - Command:
      ```bash
      docker run -itd -p 80:80 nginx
      ```  
    - This runs an NGINX container, exposing its internal port 80 to the host machine's port 80.

3. **Check Running Containers**
    - Use `docker ps` to list all running containers.
    - Key columns include container ID, image, status, and port mapping.

4. **Access NGINX from a Browser**
    - Ensure port 80 is open in the security group of the AWS instance:
        - Add an inbound rule for **Custom TCP** on port 80 with a source (e.g., "Anywhere").
    - Use the public IP of the AWS instance to access the NGINX welcome page in a browser.

5. **Manage Containers**
    - **Stop a Container**:
      ```bash
      docker stop <container-id>
      ```  
    - **List All Containers (including stopped ones)**:
      ```bash
      docker ps -a
      ```

---

### Multiple-Choice Questions (MCQs)

**1. Which Docker option is used to run a container in detached mode?**  
a) `-i`  
b) `-t`  
c) `-d`  
d) `-p`  
**Answer**: c) `-d`

**2. What does the `-p 80:80` option in `docker run` do?**  
a) Runs the container on port 8080.  
b) Publishes the container's port 80 to the host's port 80.  
c) Makes the container private.  
d) Starts the container in interactive mode.  
**Answer**: b) Publishes the container's port 80 to the host's port 80.

**3. How can you list all Docker containers, including stopped ones?**  
a) `docker ps`  
b) `docker ps -a`  
c) `docker containers`  
d) `docker list`  
**Answer**: b) `docker ps -a`

**4. After running an NGINX container, how can you access it from your browser?**  
a) Use the container ID in the browser URL.  
b) Access the public IP of the Docker container.  
c) Access the public IP of the AWS instance on port 80.  
d) Access the private IP of the container.  
**Answer**: c) Access the public IP of the AWS instance on port 80.

**5. What does the command `docker stop <container-id>` do?**  
a) Stops the Docker service.  
b) Stops the specified container.  
c) Stops all running containers.  
d) Removes the specified container.  
**Answer**: b) Stops the specified container.

**6. What command lists only the running containers?**  
a) `docker ps`  
b) `docker ps -a`  
c) `docker list`  
d) `docker info`  
**Answer**: a) `docker ps`

**7. What must be done before accessing the NGINX container from a browser?**  
a) Install a web server in the container.  
b) Add an inbound rule to open port 80 in the AWS security group.  
c) Expose all ports in the Docker container.  
d) Reboot the Docker host machine.  
**Answer**: b) Add an inbound rule to open port 80 in the AWS security group.

**8. What is the purpose of the `-it` option in `docker run`?**  
a) Runs the container in detached mode.  
b) Provides interactive access to the container with a terminal.  
c) Allocates more CPU to the container.  
d) Runs the container without networking.  
**Answer**: b) Provides interactive access to the container with a terminal.

---
### Simplified Explanation: Cleaning Up Docker Containers and Images

#### Key Commands for Cleanup

1. **Check Docker Info**
    - `docker info`: Displays information about Docker, including the number of containers and images.

2. **List All Containers**
    - `docker ps -a`: Lists all containers, including stopped ones.

3. **Delete Containers**
    - Stop the container before deletion:
      ```bash
      docker stop <container-id>
      ```  
    - Remove a container:
      ```bash
      docker rm <container-id>
      ```  
    - Forcefully remove a running container:
      ```bash
      docker rm -f <container-id>
      ```  
    - Delete multiple containers:
      ```bash
      docker rm <id1> <id2> <id3>
      ```

4. **List Images**
    - `docker images`: Lists all Docker images.

5. **Delete Images**
    - Remove an image:
      ```bash
      docker rmi <image-id>
      ```  
    - Delete multiple images:
      ```bash
      docker rmi <id1> <id2> <id3>
      ```

6. **Verify Cleanup**
    - `docker ps -a`: No containers should be listed.
    - `docker images`: No images should be listed.

---

### Multiple-Choice Questions (MCQs)

**1. Which command lists all containers, including stopped ones?**  
a) `docker ps`  
b) `docker ps -a`  
c) `docker list`  
d) `docker info`  
**Answer**: b) `docker ps -a`

**2. How do you delete a container forcefully even if it is running?**  
a) `docker rm`  
b) `docker stop <container-id>`  
c) `docker rm -f <container-id>`  
d) `docker rmi <image-id>`  
**Answer**: c) `docker rm -f <container-id>`

**3. What is the correct command to remove all stopped containers at once?**  
a) `docker rm <container-id1> <container-id2>`  
b) `docker rm -f <container-id>`  
c) `docker stop <container-id>`  
d) `docker remove-all-containers`  
**Answer**: a) `docker rm <container-id1> <container-id2>`

**4. Which command is used to list all images?**  
a) `docker ps`  
b) `docker ps -a`  
c) `docker images`  
d) `docker rmi`  
**Answer**: c) `docker images`

**5. How can you delete multiple images in a single command?**  
a) `docker images delete`  
b) `docker rmi <id1> <id2>`  
c) `docker remove all images`  
d) `docker delete <id1> <id2>`  
**Answer**: b) `docker rmi <id1> <id2>`

**6. What does the `docker rmi` command do?**  
a) Stops a running container.  
b) Removes an image.  
c) Lists all images.  
d) Removes all containers.  
**Answer**: b) Removes an image.

**7. If a container is already stopped, which command will remove it?**  
a) `docker stop <container-id>`  
b) `docker rm <container-id>`  
c) `docker rmi <container-id>`  
d) `docker delete <container-id>`  
**Answer**: b) `docker rm <container-id>`

**8. How do you start a previously stopped container?**  
a) `docker run <container-id>`  
b) `docker start <container-id>`  
c) `docker ps -a`  
d) `docker launch <container-id>`  
**Answer**: b) `docker start <container-id>`

---

### Key Points from the Lecture on Docker Containers and `docker run`

1. **Pulling Images**
    - Docker automatically pulls an image from Docker Hub if it’s not available locally.

2. **Running Containers**
    - Use `docker run` to launch containers. Options include:
        - `-i`: Interactive mode.
        - `-t`: Allocates a pseudo-terminal.
        - `-d`: Detached mode (runs the container in the background).
        - Combine options, e.g., `docker run -itd`.

3. **Assigning Names to Containers**
    - Assign a custom name using `--name`.
      ```bash
      docker run -itd --name <custom-name> <image-name>
      ```

4. **Port Mapping**
    - Map container ports to host machine ports using `-p`.
      ```bash
      docker run -itd -p <host-port>:<container-port> <image-name>
      ```  
    - Ensure the host port is not in use by other applications.

5. **Stopping and Starting Containers**
    - Stop a container: `docker stop <container-id or name>`
    - Start a stopped container: `docker start <container-id or name>`

6. **Restarting a Container**
    - Restart: `docker restart <container-id or name>`
    - Restarts a container by stopping it and starting it again.

7. **Pausing and Unpausing Containers**
    - Pause a container: `docker pause <container-id or name>`
    - Unpause a container: `docker unpause <container-id or name>`

8. **Listing Containers**
    - `docker ps`: Lists running containers.
    - `docker ps -a`: Lists all containers, including stopped ones.

---

### Multiple-Choice Questions (MCQs)

**1. What does the `-d` option in `docker run` do?**  
a) Runs the container in interactive mode.  
b) Allocates a pseudo-terminal.  
c) Runs the container in detached mode.  
d) Assigns a custom name to the container.  
**Answer**: c) Runs the container in detached mode.

**2. How do you combine the `-i`, `-t`, and `-d` options in a single command?**  
a) `docker run -itd`  
b) `docker run -id -t`  
c) `docker run -i -td`  
d) `docker run -it -d`  
**Answer**: a) `docker run -itd`

**3. What is the purpose of `--name` in the `docker run` command?**  
a) Assigns a custom name to the container.  
b) Assigns a custom name to the image.  
c) Lists the container's name.  
d) Stops the container by name.  
**Answer**: a) Assigns a custom name to the container.

**4. In the command `docker run -p 8000:80 nginx`, what does `8000:80` signify?**  
a) Exposes port 80 on the host and maps it to port 8000 on the container.  
b) Exposes port 8000 on the container and maps it to port 80 on the host.  
c) Exposes port 80 on the container and maps it to port 8000 on the host.  
d) Maps ports 8000 and 80 on the host.  
**Answer**: c) Exposes port 80 on the container and maps it to port 8000 on the host.

**5. How do you restart a container?**  
a) `docker stop <container-id>`  
b) `docker restart <container-id>`  
c) `docker run <container-id>`  
d) `docker start <container-id>`  
**Answer**: b) `docker restart <container-id>`

**6. What command is used to pause a container?**  
a) `docker stop <container-id>`  
b) `docker pause <container-id>`  
c) `docker suspend <container-id>`  
d) `docker freeze <container-id>`  
**Answer**: b) `docker pause <container-id>`

**7. Which of the following commands can unpause a container?**  
a) `docker resume <container-id>`  
b) `docker start <container-id>`  
c) `docker unpause <container-id>`  
d) `docker run <container-id>`  
**Answer**: c) `docker unpause <container-id>`

**8. What does the command `docker ps` display?**  
a) All containers, including stopped ones.  
b) Only the running containers.  
c) All images available locally.  
d) The logs of a running container.  
**Answer**: b) Only the running containers.

**9. What will happen if two containers are assigned the same name during launch?**  
a) The second container will overwrite the first.  
b) Docker will throw an error about the naming conflict.  
c) Both containers will run without issues.  
d) The second container will use a randomly generated name instead.  
**Answer**: b) Docker will throw an error about the naming conflict.

**10. How can you verify if a container is paused?**  
a) `docker ps -a`  
b) `docker inspect <container-id>`  
c) `docker info`  
d) `docker pause <container-id>`  
**Answer**: c) `docker info`

