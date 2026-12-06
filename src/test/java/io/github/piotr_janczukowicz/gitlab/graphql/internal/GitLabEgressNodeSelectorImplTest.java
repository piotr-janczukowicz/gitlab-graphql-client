package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEgressNodeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"artifactsEgress\":\"1\"" + "," + "\"date\":\"x\"" + ","
            + "\"packagesEgress\":\"1\"" + "," + "\"registryEgress\":\"1\"" + "," + "\"repositoryEgress\":\"1\"" + ","
            + "\"totalEgress\":\"1\"" + "}";

    private static List<Object> readWithArguments(final GitLabEgressNodeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactsEgress());
        values.add(selector.date());
        values.add(selector.packagesEgress());
        values.add(selector.registryEgress());
        values.add(selector.repositoryEgress());
        values.add(selector.totalEgress());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEgressNodeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabEgressNodeSelectorImpl::new, GitLabEgressNodeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(BigInteger.ONE, "x", BigInteger.ONE, BigInteger.ONE, BigInteger.ONE, BigInteger.ONE);
    }
}
