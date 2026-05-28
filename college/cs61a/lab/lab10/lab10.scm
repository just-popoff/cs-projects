(define (over-or-under num1 num2) (if (> num1 num2) 1 (if (< num1 num2) -1 0)))

(define (make-adder num) (lambda (inc) (+ num inc)))

(define (composed f g) (lambda (x) (f (g x))))

(define (square n) (* n n))

(define (pow base exp)
    (cond 
        ((= exp 1) base)
        ((= exp 2) (square base))
        ((odd? exp) (* base (square (pow base (/ (- exp 1) 2)))))
        (else (square (pow base (/ exp 2))))
    )
)