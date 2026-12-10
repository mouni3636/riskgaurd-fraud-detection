from flask import Flask, request, jsonify
import os, requests
app = Flask(__name__)
GEMINI_KEY = os.getenv("GEMINI_API_KEY", "PASTE_YOUR_KEY_HERE")

def get_ai(score, decision, data):
    try:
        url = f"https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key={GEMINI_KEY}"
        prompt = f"You are fraud AI. Order: {data}, Score: {score}, Decision: {decision}. Explain in 2 simple lines in easy English why this decision."
        r = requests.post(url, json={"contents":[{"parts":[{"text":prompt}]}]}, timeout=10)
        return r.json()['candidates'][0]['content']['parts'][0]['text']
    except:
        return f"Rule-based: Score {score} led to {decision}."

@app.route('/evaluate', methods=['POST'])
def evaluate():
    data = request.json
    amount = int(data.get('amount', 0))
    is_new = data.get('isNewUser', False)
    coupon = data.get('couponCode','')
    payment = data.get('paymentMethod','')
    city = data.get('city','')
    score = 10; reasons=[]
    if amount > 10000: score+=40; reasons.append(f"High amount Rs.{amount}")
    elif amount > 5000: score+=20; reasons.append(f"Medium amount Rs.{amount}")
    if is_new: score+=25; reasons.append("New user / new device")
    if coupon.upper()=="FREEDOM50": score+=20; reasons.append("Suspicious coupon")
    if payment=="COD" and amount>8000: score+=15; reasons.append("High value COD")
    if city in ["Delhi","Mumbai"]: score+=5; reasons.append("High-risk city")
    score = min(score,100)
    decision = "block" if score>=90 else "REVIEW" if score>=75 else "WARN" if score>=40 else "ALLOW"
    ai = get_ai(score, decision, data)
    return jsonify({"riskScore":score,"decision":decision,"reason":", ".join(reasons) or "Normal order","aiExplanation":ai})

if __name__=='__main__':
    app.run(port=5001, debug=True)