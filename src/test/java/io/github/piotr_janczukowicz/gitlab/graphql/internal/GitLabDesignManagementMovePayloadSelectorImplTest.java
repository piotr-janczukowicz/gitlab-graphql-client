package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionCopyState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDesignManagementMovePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"designCollection\":{\"copyState\": \"READY\"}" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabDesignManagementMovePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.designCollection(GitLabDesignCollectionSelector::copyState));
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDesignManagementMovePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDesignManagementMovePayloadSelectorImpl::new,
                GitLabDesignManagementMovePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitLabDesignCollectionCopyState.READY, List.of("x"));
    }
}
