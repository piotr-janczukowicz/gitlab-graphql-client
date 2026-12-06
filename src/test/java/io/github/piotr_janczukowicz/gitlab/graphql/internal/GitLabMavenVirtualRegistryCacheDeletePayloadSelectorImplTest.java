package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenRegistrySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMavenVirtualRegistryCacheDeletePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"registry\":{\"description\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabMavenVirtualRegistryCacheDeletePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.registry(GitLabMavenRegistrySelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMavenVirtualRegistryCacheDeletePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMavenVirtualRegistryCacheDeletePayloadSelectorImpl::new,
                GitLabMavenVirtualRegistryCacheDeletePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}
