import './syles.css'


type Props = {
    text:string;
}

export function ButtonSecondary({text}:Props){

    return (
        <div className="dsc-btn dsc-btn-white">
        {text}
        </div>
    );
}

