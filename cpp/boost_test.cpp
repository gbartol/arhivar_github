#include <iostream>
#include <boost/lambda/lambda.hpp>

int main() {
    using namespace boost::lambda;
    int x = 5;
    auto f = _1 + 10;
    std::cout << "Boost lambda result: " << f(x) << std::endl;
    return 0;
}
