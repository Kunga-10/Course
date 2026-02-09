import React, { useState } from 'react'
import Card from './Card'
import {FiChevronLeft, FiChevronRight} from 'react-icons/fi';

const Testominals = (props) => {
    let reviews=props.reviews;
    const[index,setIndex] = useState( 0 );

    const leftShiftHandler=() =>{
       if(index-1 < 0 )
       {
         setIndex(reviews.length-1);
       }
       else{
        setIndex(index-1);
       }
    }

    const rightShiftHandler=() =>{
      
        if(index + 1 >=reviews.length)
        {
          setIndex(0);
        }
        else{
         setIndex(index+1);
        }
    }

    const supriseMeHandler=() =>{

        const ranIndex=Math.floor(Math.random() * reviews.length);
        setIndex(ranIndex);


    }

    const resetHandler = () => {
        setIndex(0);
    }

    return (
    <div className="w-[85vw} md:w-[700px] bg-white  flex flex-col justify-center
    items-center mt-10 p-10 transition-all duration-700 hover:shadow-xl">
      <div>
        <Card review={reviews[index]}></Card>
      </div>

     <div className='flex justify-center text-3xl mt-5 gap-3 text-violet-400 font-bold '>
        <button onClick={leftShiftHandler} className='cursor-pointer hover:text-violet-500  '>
            <FiChevronLeft/>
        </button>
        <button onClick={rightShiftHandler} className='cursor-pointer hover:text-violet-500  '>
        <FiChevronRight/>
        </button>
     </div>
 
     <div className='flex flex-wrap justify-center gap-3 mt-4'>
        <button
          onClick={supriseMeHandler}
          className='cursor-pointer font-bold text-md text-center bg-violet-500 text-white py-2 px-10 rounded-md hover:bg-violet-600 transition'
        >
            Suprise Me
        </button>
        <button
          onClick={resetHandler}
          disabled={index === 0}
          className='cursor-pointer font-bold text-md text-center border border-violet-500 text-violet-600 py-2 px-10 rounded-md hover:bg-violet-50 transition disabled:cursor-not-allowed disabled:opacity-50'
        >
            Reset
        </button>
     </div>

    </div>
   )
}

export default Testominals
