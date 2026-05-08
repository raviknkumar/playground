// 3rd pgm
evenPromise = (count) => {
    return  new Promise((resolve, reject) => {
        if(count % 2 == 0){
            resolve("is even number")
        } else
        {
            reject("is odd number")
        }
    });
}

// finally
evenPromise(21)
    .then(res => {
        console.log(res);
    }).catch(err => {
        console.error("Error:", err);
    }).finally(() => {
        console.log("Promise completed");
    });