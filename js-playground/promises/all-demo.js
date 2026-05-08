// 4th pgm
evenPromise = (count) => {
    return  new Promise((resolve, reject) => {
        if(count % 2 == 0){
            resolve(`${count} is even number`)
        } else
        {
            reject(`${count} is odd number`)
        }
    });
}


promiseAll = () => {
    let arr = [1,2,3,4,5];

    promises = []
    for(let el of arr){
        let pr = evenPromise(el)
        promises = [...promises, pr]
    }
    
    Promise.all(promises)
        .then(res => {
            console.log("All results:", res)
        }).catch(err => {
            console.error("promise all err: ", err);
        });
}


promiseAllSettled = () => {
    let arr = [1, 2, 3, 4, 5];

    promises = []
    for (let el of arr) {
        let pr = evenPromise(el)
        promises = [...promises, pr]
    }
    Promise.allSettled(promises)
        .then(res => {
            console.log("All settled results:", res)
        }).catch(err => {
            console.error("promise all settled err: ", err);
        });
}


/**
 * This returned promise fulfills when any of the input's promises fulfills, with this first fulfillment value.
 *  It rejects when all of the input's promises reject (including when an empty iterable is passed)
 */
promiseAnySuccess = () => {
    let arr = [1, 2, 3, 4, 5];

    promises = []
    for (let el of arr) {
        let pr = evenPromise(el)
        promises = [...promises, pr]
    }
    Promise.any(promises)
        .then(res => {
            console.log("Any results:", res)
        }).catch(err => {
            console.error("promise any err: ", err);
        });
}

promiseAllFail = () => {
    let arr = [1, 3, 5];

    promises = []
    for (let el of arr) {
        let pr = evenPromise(el)
        promises = [...promises, pr]
    }
    Promise.any(promises)
        .then(res => {
            console.log("all fail results:", res)
        }).catch(err => {
            console.error("promise all fail err: ", err);
        });
}


promiseAnyAllSuccess = () => {
    let arr = [2,4,6,8,10];

    promises = []
    for (let el of arr) {
        let pr = evenPromise(el)
        promises = [...promises, pr]
    }
    Promise.any(promises)
        .then(res => {
            console.log("all success results:", res)
        }).catch(err => {
            console.error("promise all success err: ", err);
        });
}

//  waits for the first (quickest) promise to settle, and returns the result/error accordingly.
promiseRace = () => {
    let arr = [1,2,4,6,8,10];

    promises = []
    for (let el of arr) {
        let pr = evenPromise(el)
        promises = [...promises, pr]
    }
    Promise.race(promises)
        .then(res => {
            console.log("all success results:", res)
        }).catch(err => {
            console.error("promise all success err: ", err);
        });   
}


promiseRace();