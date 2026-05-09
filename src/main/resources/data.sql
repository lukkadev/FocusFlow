-- Dados de exemplo. Roda toda vez que sobe.
DELETE FROM tasks;

INSERT INTO tasks (title, description, completed, priority, color, category, created_at, updated_at) VALUES
('Revisar PR do João',          'Lógica de paginação e cobertura de testes',          false, 'URGENT', 'RED',    'WORK',    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Pagar fatura do cartão',      'Vencimento amanhã — fatura de novembro',             false, 'URGENT', 'RED',    'FINANCE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Reunião 1:1 com a líder',     'Preparar tópicos de carreira',                       false, 'HIGH',   'ORANGE', 'WORK',    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Estudar Spring Security',     'Capítulos 4 e 5 do livro',                           false, 'MEDIUM', 'BLUE',   'STUDY',   CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Ler artigo sobre TDAH',       'Estratégias de organização visual',                  false, 'LOW',    'BLUE',   'STUDY',   CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Resposta para o cliente X',   'Esclarecer dúvida sobre integração',                 false, 'HIGH',   'YELLOW', 'WORK',    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Levar o carro na revisão',    'Revisão de 30 mil km',                               false, 'MEDIUM', 'YELLOW', 'PERSONAL',CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Consulta com a dentista',     'Sexta às 10h',                                       false, 'MEDIUM', 'PINK',   'HEALTH',  CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Treino na academia',          'Treino A — peito e tríceps',                         false, 'LOW',    'PINK',   'HEALTH',  CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Ideia: app de hábitos',       'Rascunhar fluxo principal e modelo de dados',        false, 'LOW',    'PURPLE', 'IDEAS',   CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Estrutura do portfolio novo', 'Esboço de design e tecnologias',                     false, 'LOW',    'PURPLE', 'IDEAS',   CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Organizar o armário',         'Separar roupas para doação',                         false, 'LOW',    'GRAY',   'HOME',    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Conferir extrato bancário',   'Confirmar débitos de novembro',                      true,  'LOW',    'GREEN',  'FINANCE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Backup das fotos do celular', 'Subir para a nuvem',                                 true,  'MEDIUM', 'GREEN',  'PERSONAL',CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Criar template de README',    'Para usar nos próximos projetos',                    true,  'LOW',    'GREEN',  'WORK',    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
