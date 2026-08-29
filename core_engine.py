import sys
import json
import urllib.request
import urllib.error

class HumanoidAIEngine:
    def __init__(self, api_key: str):
        self.api_key = api_key
        self.api_url = f"https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key={self.api_key}"

    def process_ai_query(self, prompt: str) -> str:
        payload = {
            "contents": [{
                "parts": [{"text": prompt}]
            }]
        }
        
        headers = {'Content-Type': 'application/json'}
        req = urllib.request.Request(
            self.api_url, 
            data=json.dumps(payload).encode('utf-8'), 
            headers=headers, 
            method='POST'
        )

        try:
            with urllib.request.urlopen(req) as response:
                response_data = json.loads(response.read().decode('utf-8'))
                candidate = response_data.get('candidates', [{}])[0]
                content = candidate.get('content', {})
                parts = content.get('parts', [{}])[0]
                return parts.get('text', 'No response generated.')
        except urllib.error.HTTPError as e:
            return f"API Error: {e.code} - {e.reason}"
        except Exception as e:
            return f"System Error: {str(e)}"

if __name__ == "__main__":
    engine = HumanoidAIEngine("YOUR_GEMINI_API_KEY_HERE")
    if len(sys.argv) > 1:
        user_prompt = sys.argv[1]
        print(engine.process_ai_query(user_prompt))
    else:
        print("Engine Initialized Successfully.")
