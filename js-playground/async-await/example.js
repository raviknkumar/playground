fetch('https://jsonplaceholder.typicode.com/todos/1')
    .then(response => response.json())
    .then(json => console.log(json))

// using await
const getTodo = async (id) => {
    let res = await fetch(`https://jsonplaceholder.typicode.com/todos/${id}`)
    console.log("Res: ", res.data);
}

const getTodoErr = async (id) => {
    try{
        let res = await fetch(`https://jsonplaceholderErr.typicode.com/todos/${id}`)
        console.log("Res: ", res);
    } catch(err) {
        console.error("error getting todo -1, error:", err)
    }
}

execute1 = () => {
    try {
        getTodo(1)
    } catch (err) {
        console.error("error getting todo 1, error:", err)
    }
}

execute2 = () => {
    getTodoErr(1);
}

execute1();
execute2();