module io.github.piotr_janczukowicz.gitlabgraphqlclient {
    requires transitive io.github.piotr_janczukowicz.gitlabclient;
    requires transitive common.graphql;
    requires static org.jspecify;
    requires static java.compiler;

    exports io.github.piotr_janczukowicz.gitlab.graphql;
    exports io.github.piotr_janczukowicz.gitlab.graphql.model;
}
