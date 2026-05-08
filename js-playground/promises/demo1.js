evenPromise = (count) => {
    return new Promise((resolve, reject) => {
        if(count % 2 == 0){
            let resp = {
                "data": {
                    count
                },
                "resp": {
                    "result": "count is even"
                }
            }
            resolve(resp)
        } else
        {
            reject(`count: ${count} is odd number`)
        }
    });
}

evenPromise(2)
    .then(res => {
        console.log(JSON.stringify(res))
    });

input -> func1 ->  output -> fun2 -> output -> func3 -> endRes   

func1(ip)
    .then(res1 => {
        func2(res1)
            .then(res2 => {
                func3(endRes => {
                    console.log(endRes);
                    func4()
                    .then()
                    .catch()
                }).catch(func3Err => {
                    handleFunc3Err(func3Err);
                })
            }).catch(fun2Err => {
                handleFunc3Err(func2Err);
            })
    }).catch(fun1Err => {
        handleFunc1Err(fun1Err);
    });

function getEndRes = async (ip) => {
    try {
        const res1 = await func1(ip);
        console.log("something");
        const res2 = await func2(res1);
        const endRes = await func3(res1);
    } catch(err) {
        handleErr(err);
    }
}    