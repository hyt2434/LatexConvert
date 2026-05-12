FROM texlive/texlive:latest
WORKDIR /workspace
COPY compiler.sh /usr/local/bin/compiler.sh
RUN chmod +x /usr/local/bin/compiler.sh
COPY templates ./templates
ENTRYPOINT ["/usr/local/bin/compiler.sh"]
