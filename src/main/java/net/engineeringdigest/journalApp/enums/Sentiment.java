package net.engineeringdigest.journalApp.enums;

public enum Sentiment {
    HAPPY,

    SAD,

    ANGRY,

    ANXIOUS
}


//JWT (JSON Web Token) is a way to securely transmit information between parties as a JSON object.
//JWT is a compact url-safe token that can carry info between parties.

//Its a string consisting of three parts, separated by dots : Header, Payload, Signature

//The header typically consists of two parts: the type of the token (JWT) and the signing algorithm being used, such as
//HMAC SHA256 or RSA.

// Payload contains claims or data that is being sent.

//The signature is used to verify that the sender of the JWT is who it says it is and to ensure that the message wasn't
// changed along the way.
//To create the signature part, you have to take the encoded header, the encoded payload, a secret, the algorithm
// specified in the header, and sign that.

// JWT is needed because basicAuth can be easily decoded and the username and password might be exposed. JWT generates
// token which have an expiry time/date too. This token is being sent. Baar baar username pass bhjne ki zrurt ni h hrr
// req pe.
