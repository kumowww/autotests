import requests

from api_testing_framework.utils.api_client import ApiClient


def test_api_client_sends_bearer_token(monkeypatch):
    sent_headers = {}

    def fake_send(request, **kwargs):
        sent_headers.update(request.headers)
        response = requests.Response()
        response.status_code = 200
        response.url = request.url
        return response

    with ApiClient(base_url="https://example.test", token="test-token") as client:
        monkeypatch.setattr(client.session, "send", fake_send)
        response = client.get("users/1")

    assert response.status_code == 200
    assert sent_headers["Authorization"] == "Bearer test-token"
