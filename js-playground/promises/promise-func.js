// 2nd pgm
evenPromise = (count) => {
    return new Promise((resolve, reject) => {
        if(count % 2 == 0){
            resolve(`${count} is even number`)
        } else
        {
            reject(`count: ${count} is odd number`)
        }
    });
}

// complete syntax
evenPromise(2).then(
    function successValue(result) {
        console.log("First Call:" ,result);
    },
 )
// executes if there is an error
.catch(
    function errorValue(result) {
        console.log(result);
    }
);

console.log("After promise");

evenPromise(2).then(
    function successValue(result) {
        console.log("succValue: ", result);
    },
    function errorValue(err) {
        console.log("errorValue error:", result);
    }
 )
// executes if there is an error
.catch(
    function errorValue(result) {
        console.log(result);
    }
);

evenPromise(2)
    .then(res => {
        console.log(res);
    }).catch(err => {
        console.error("Error:", err);
    })
    
evenPromise(21)
    .then(res => {
        console.log(res);
    }).catch(err => {
        console.error("Error for 21:", err);
    });
    
evenPromise(21)
    .catch(err => {
        console.error("Error:", err);
    }).then((res) => {
        console.log("error not thrown in catch, so executing this", res);
    });
    
evenPromise(23)
    .then(
        null,
        err => {
            console.error("Error for 23:", err);
        }
        );
        
evenPromise(25)
    .then(res => {})
    .catch(
        err => {
            console.error("Error for 25:", err);
        }
    );


// finally
evenPromise(21)
    .then(res => {
        console.log(res);
    }).catch(err => {
        console.error("Error:", err);
    }).finally(() => {
        console.log("Promise completed");
    });

// promise chaining
evenPromise(20)
    .then(res => {
         console.log("Chaining:\n", res) 
         evenPromise(21)
            .then(res => console.log(res))
            .catch(err => err)
        })
    .catch(err => {
        console.error("First catch block:", err)
    });
    
evenPromise(20)
    .then(res => {
         console.log("Chaining 2 demo:\n", res) 
         return evenPromise(44)
        })
        .then(res => console.log("44 res:", res))
    .catch(err => {
        console.error("Outside catch block:", err)
    });