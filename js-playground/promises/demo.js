// 1st pgm
count = 1


// Promise.reject
promiseFailure = Promise.reject(new Error("fail"))
promiseFailure.then(
    () => {
      // not called
    },
    (error) => {
      console.error(error); // Stacktrace
      console.log(""); 
    },
  );
 

promiseSucc = Promise.resolve(3);
promiseSucc.then(res => console.log("resolved: ", res)).catch(err => console.error(err));

const isEven = new Promise((resolve, reject) => {
    if(count % 2 == 0){
        resolve("is even number")
    } else
    {
        reject("is odd number")
    }
});

console.log(isEven)


